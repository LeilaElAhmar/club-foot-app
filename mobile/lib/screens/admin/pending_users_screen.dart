import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

import '../../models/pending_user_model.dart';
import '../../providers/admin_provider.dart';
import 'user_detail_screen.dart';

class AdminPendingUsersScreen extends StatefulWidget {
  const AdminPendingUsersScreen({super.key});

  @override
  State<AdminPendingUsersScreen> createState() =>
      _AdminPendingUsersScreenState();
}

class _AdminPendingUsersScreenState
    extends State<AdminPendingUsersScreen> {

  @override
  void initState() {
    super.initState();
    WidgetsBinding.instance.addPostFrameCallback((_) {
      Provider.of<AdminProvider>(context, listen: false)
          .fetchAllUsers();   // ✅ CHANGÉ ICI
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Liste des utilisateurs'), // ✅ changé titre
        backgroundColor: Colors.blue,
      ),
      body: Consumer<AdminProvider>(
        builder: (context, provider, child) {

          if (provider.isLoading) {
            return const Center(
              child: CircularProgressIndicator(
                color: Colors.amber,
              ),
            );
          }

          if (provider.users.isEmpty) {   // ✅ CHANGÉ ICI
            return const Center(
              child: Text(
                'Aucun utilisateur trouvé',
                style: TextStyle(fontSize: 16),
              ),
            );
          }

          return RefreshIndicator(
            onRefresh: () => provider.fetchAllUsers(),  // ✅ CHANGÉ
            child: ListView.builder(
              padding: const EdgeInsets.all(16.0),
              itemCount: provider.users.length,   // ✅ CHANGÉ
              itemBuilder: (context, index) {
                final user = provider.users[index];   // ✅ CHANGÉ
                return _buildUserCard(user);
              },
            ),
          );
        },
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

    return Card(
      margin: const EdgeInsets.only(bottom: 16.0),
      elevation: 4,
      child: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Row(
              mainAxisAlignment: MainAxisAlignment.spaceBetween,
              children: [
                Expanded(
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      Text(
                        '${user.profile.nom ?? ''} ${user.profile.prenom ?? ''}',
                        style: const TextStyle(
                          fontSize: 18,
                          fontWeight: FontWeight.bold,
                        ),
                      ),
                      const SizedBox(height: 4),
                      Text(
                        user.email,
                        style: const TextStyle(
                          fontSize: 14,
                          color: Colors.grey,
                        ),
                      ),
                    ],
                  ),
                ),
                Container(
                  padding: const EdgeInsets.symmetric(
                    horizontal: 12,
                    vertical: 6,
                  ),
                  decoration: BoxDecoration(
                    color: roleColor.withOpacity(0.1),
                    borderRadius: BorderRadius.circular(12),
                    border: Border.all(color: roleColor),
                  ),
                  child: Text(
                    roleLabel,
                    style: TextStyle(
                      color: roleColor,
                      fontWeight: FontWeight.w500,
                    ),
                  ),
                ),
              ],
            ),
            const SizedBox(height: 12),
            Row(
              children: [
                Expanded(
                  child: Text(
                    'Statut: ${user.status}',
                    style: const TextStyle(
                      fontSize: 12,
                      color: Colors.grey,
                    ),
                  ),
                ),
                IconButton(
                  onPressed: () {
                    Navigator.push(
                      context,
                      MaterialPageRoute(
                        builder: (context) =>
                            UserDetailScreen(user: user),
                      ),
                    );
                  },
                  icon: const Icon(
                    Icons.visibility,
                    color: Colors.amber,
                  ),
                ),
              ],
            ),
          ],
        ),
      ),
    );
  }
}