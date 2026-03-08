import 'package:flutter/material.dart';
import '../../core/theme/app_theme.dart';
import '../../models/pending_user_model.dart';
import '../../services/api_service.dart';
import '../../widgets/loading_widget.dart';

class UserValidationScreen extends StatefulWidget {
  const UserValidationScreen({super.key});

  @override
  State<UserValidationScreen> createState() => _UserValidationScreenState();
}

class _UserValidationScreenState extends State<UserValidationScreen> {
  List<PendingUserDetails> pendingUsers = [];
  bool isLoading = true;
  String? error;

  @override
  void initState() {
    super.initState();
    _loadPendingUsers();
  }

  Future<void> _loadPendingUsers() async {
    try {
      setState(() {
        isLoading = true;
        error = null;
      });

      final users = await ApiService.getAllUsersWithDetails();
      
      setState(() {
        // Filter only PENDING users
        pendingUsers = users.where((u) => u.status == 'PENDING').toList();
        isLoading = false;
      });
    } catch (e) {
      setState(() {
        error = e.toString();
        isLoading = false;
      });
    }
  }

  Future<void> _approveUser(int userId) async {
    try {
      showDialog(
        context: context,
        barrierDismissible: false,
        builder: (_) => const Center(child: CircularProgressIndicator(color: AppTheme.masYellow)),
      );

      await ApiService.approveUser(userId);
      
      if (mounted) {
        Navigator.pop(context); // Close loading dialog
        ScaffoldMessenger.of(context).showSnackBar(
          const SnackBar(content: Text('Utilisateur approuvé avec succès')),
        );
        _loadPendingUsers(); // Reload the list
      }
    } catch (e) {
      if (mounted) {
        Navigator.pop(context);
        ScaffoldMessenger.of(context).showSnackBar(
          SnackBar(content: Text('Erreur: ${e.toString()}')),
        );
      }
    }
  }

  Future<void> _rejectUser(int userId) async {
    try {
      showDialog(
        context: context,
        barrierDismissible: false,
        builder: (_) => const Center(child: CircularProgressIndicator(color: AppTheme.masYellow)),
      );

      await ApiService.rejectUser(userId);
      
      if (mounted) {
        Navigator.pop(context); // Close loading dialog
        ScaffoldMessenger.of(context).showSnackBar(
          const SnackBar(content: Text('Utilisateur rejeté avec succès')),
        );
        _loadPendingUsers(); // Reload the list
      }
    } catch (e) {
      if (mounted) {
        Navigator.pop(context);
        ScaffoldMessenger.of(context).showSnackBar(
          SnackBar(content: Text('Erreur: ${e.toString()}')),
        );
      }
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Validation des Comptes'),
      ),
      body: Container(
        decoration: BoxDecoration(
          gradient: AppTheme.getGradient(context),
        ),
        child: isLoading
            ? const LoadingWidget(message: 'Chargement des demandes en attente...')
            : error != null
                ? Center(
                    child: Column(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: [
                        Icon(Icons.error_outline, size: 64, color: AppTheme.masYellow),
                        const SizedBox(height: 16),
                        Text('Erreur: $error', style: const TextStyle(color: Colors.white)),
                        const SizedBox(height: 16),
                        ElevatedButton(
                          onPressed: _loadPendingUsers,
                          child: const Text('Réessayer'),
                        ),
                      ],
                    ),
                  )
                : RefreshIndicator(
                    onRefresh: _loadPendingUsers,
                    color: AppTheme.masYellow,
                    child: pendingUsers.isEmpty
                        ? Center(
                            child: Column(
                              mainAxisAlignment: MainAxisAlignment.center,
                              children: [
                                Icon(
                                  Icons.check_circle_outline,
                                  size: 80,
                                  color: Colors.white.withOpacity(0.5),
                                ),
                                const SizedBox(height: 16),
                                Text(
                                  'Aucune demande en attente',
                                  style: TextStyle(
                                    fontSize: 18,
                                    color: Colors.white.withOpacity(0.7),
                                  ),
                                ),
                              ],
                            ),
                          )
                        : ListView.builder(
                            padding: const EdgeInsets.all(16),
                            itemCount: pendingUsers.length,
                            itemBuilder: (context, index) {
                              final user = pendingUsers[index];
                              return _buildUserCard(user);
                            },
                          ),
                  ),
      ),
    );
  }

  Widget _buildUserCard(PendingUserDetails user) {
    String roleLabel = '';
    Color roleColor = Colors.grey;

    switch (user.role) {
      case 'JOUEUR':
        roleLabel = 'Joueur';
        roleColor = Colors.blue;
        break;
      case 'ENCADRANT':
        roleLabel = 'Encadrant';
        roleColor = Colors.orange;
        break;
      case 'ADHERENT':
        roleLabel = 'Adhérent';
        roleColor = Colors.green;
        break;
      case 'ADMIN':
        roleLabel = 'Administrateur';
        roleColor = Colors.purple;
        break;
      default:
        roleLabel = user.role;
    }

    return Container(
      margin: const EdgeInsets.only(bottom: 16),
      decoration: AppTheme.containerDecoration(context),
      child: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Row(
              children: [
                CircleAvatar(
                  backgroundColor: AppTheme.masYellow,
                  radius: 30,
                  child: user.profile.photo != null && user.profile.photo!.isNotEmpty
                      ? ClipOval(
                          child: Image.network(
                            user.profile.photo!,
                            width: 60,
                            height: 60,
                            fit: BoxFit.cover,
                            errorBuilder: (_, __, ___) => Icon(
                              Icons.person,
                              size: 30,
                              color: AppTheme.masBlack,
                            ),
                          ),
                        )
                      : Icon(
                          Icons.person,
                          size: 30,
                          color: AppTheme.masBlack,
                        ),
                ),
                const SizedBox(width: 16),
                Expanded(
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      Text(
                        '${user.profile.nom} ${user.profile.prenom}',
                        style: const TextStyle(
                          fontSize: 18,
                          fontWeight: FontWeight.bold,
                          color: Colors.white,
                        ),
                      ),
                      const SizedBox(height: 4),
                      Text(
                        user.email,
                        style: TextStyle(
                          fontSize: 14,
                          color: Colors.white.withOpacity(0.7),
                        ),
                      ),
                      const SizedBox(height: 8),
                      Container(
                        padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 4),
                        decoration: BoxDecoration(
                          color: roleColor.withOpacity(0.2),
                          borderRadius: BorderRadius.circular(8),
                          border: Border.all(color: roleColor, width: 1),
                        ),
                        child: Text(
                          roleLabel,
                          style: TextStyle(fontSize: 12, color: roleColor, fontWeight: FontWeight.bold),
                        ),
                      ),
                    ],
                  ),
                ),
              ],
            ),
            const Divider(color: Colors.white24, height: 24),
            Row(
              children: [
                Expanded(
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      _buildInfoRow(Icons.email, user.email),
                      if (user.profile.telephone != null && user.profile.telephone!.isNotEmpty)
                        _buildInfoRow(Icons.phone, user.profile.telephone!),
                      if (user.profile.dateNaissance != null && user.profile.dateNaissance!.isNotEmpty)
                        _buildInfoRow(Icons.cake, user.profile.dateNaissance!),
                    ],
                  ),
                ),
              ],
            ),
            const SizedBox(height: 16),
            Row(
              children: [
                Expanded(
                  child: ElevatedButton.icon(
                    onPressed: user.userId != null ? () => _rejectUser(user.userId!) : null,
                    icon: const Icon(Icons.close),
                    label: const Text('Refuser'),
                    style: ElevatedButton.styleFrom(
                      backgroundColor: Colors.red,
                      foregroundColor: Colors.white,
                      padding: const EdgeInsets.symmetric(vertical: 12),
                    ),
                  ),
                ),
                const SizedBox(width: 12),
                Expanded(
                  child: ElevatedButton.icon(
                    onPressed: user.userId != null ? () => _approveUser(user.userId!) : null,
                    icon: const Icon(Icons.check),
                    label: const Text('Approuver'),
                    style: ElevatedButton.styleFrom(
                      backgroundColor: AppTheme.masYellow,
                      foregroundColor: AppTheme.masBlack,
                      padding: const EdgeInsets.symmetric(vertical: 12),
                    ),
                  ),
                ),
              ],
            ),
          ],
        ),
      ),
    );
  }

  Widget _buildInfoRow(IconData icon, String text) {
    return Padding(
      padding: const EdgeInsets.only(bottom: 4),
      child: Row(
        children: [
          Icon(icon, size: 16, color: Colors.white70),
          const SizedBox(width: 8),
          Text(
            text,
            style: TextStyle(color: Colors.white.withOpacity(0.8), fontSize: 13),
          ),
        ],
      ),
    );
  }
}
