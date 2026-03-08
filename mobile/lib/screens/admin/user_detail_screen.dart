import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

import '../../models/pending_user_model.dart';
import '../../providers/admin_provider.dart';

class UserDetailScreen extends StatelessWidget {
  final PendingUserDetails user;

  const UserDetailScreen({super.key, required this.user});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Détails de l\'utilisateur'),
        backgroundColor: Colors.blue,
      ),
      body: Consumer<AdminProvider>(
        builder: (context, provider, child) {
          return SingleChildScrollView(
            padding: const EdgeInsets.all(16.0),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                _buildUserInfoSection(),
                const SizedBox(height: 20),
                _buildProfileSection(),
                const SizedBox(height: 20),
                _buildActionButtons(context, provider),
              ],
            ),
          );
        },
      ),
    );
  }

  Widget _buildUserInfoSection() {
    return Card(
      elevation: 4,
      child: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            const Text(
              'Informations générales',
              style: TextStyle(
                fontSize: 18,
                fontWeight: FontWeight.bold,
                color: Colors.blue,
              ),
            ),
            const SizedBox(height: 12),
            _buildInfoRow('ID:', user.userId.toString()),
            _buildInfoRow('Email:', user.email),
            _buildInfoRow('Rôle:', _getRoleLabel(user.role)),
            _buildInfoRow('Statut:', _getStatusLabel(user.status)),
            _buildInfoRow('Date d\'inscription:', user.createdAt),
          ],
        ),
      ),
    );
  }

  Widget _buildProfileSection() {
    return Card(
      elevation: 4,
      child: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            const Text(
              'Profil',
              style: TextStyle(
                fontSize: 18,
                fontWeight: FontWeight.bold,
                color: Colors.blue,
              ),
            ),
            const SizedBox(height: 12),
            if (user.profile.nom != null)
              _buildInfoRow('Nom:', user.profile.nom!),
            if (user.profile.prenom != null)
              _buildInfoRow('Prénom:', user.profile.prenom!),
            if (user.profile.dateNaissance != null)
              _buildInfoRow('Date de naissance:', user.profile.dateNaissance!),
            if (user.profile.telephone != null)
              _buildInfoRow('Téléphone:', user.profile.telephone!),
            if (user.profile.matricule != null)
              _buildInfoRow('Matricule:', user.profile.matricule!),
            if (user.profile.lieuNaissance != null)
              _buildInfoRow('Lieu de naissance:', user.profile.lieuNaissance!),
            if (user.profile.cinParent != null)
              _buildInfoRow('CIN Parent:', user.profile.cinParent!),
            if (user.profile.telephoneParent != null)
              _buildInfoRow('Téléphone Parent:', user.profile.telephoneParent!),
            if (user.profile.categorie != null)
              _buildInfoRow('Catégorie:', user.profile.categorie!),
            if (user.profile.numeroCategorie != null)
              _buildInfoRow('Numéro de catégorie:', user.profile.numeroCategorie!),
            if (user.profile.cin != null)
              _buildInfoRow('CIN:', user.profile.cin!),
            if (user.profile.diplomes != null)
              _buildInfoRow('Diplômes:', user.profile.diplomes!),
            if (user.profile.salaire != null)
              _buildInfoRow('Salaire:', user.profile.salaire!.toString()),
            if (user.profile.dateAdmission != null)
              _buildInfoRow('Date d\'admission:', user.profile.dateAdmission!),
            if (user.profile.fichePaiement != null)
              _buildInfoRow('Fiche de paiement:', user.profile.fichePaiement!),
            if (user.profile.emailContact != null)
              _buildInfoRow('Email de contact:', user.profile.emailContact!),
          ],
        ),
      ),
    );
  }

  Widget _buildActionButtons(BuildContext context, AdminProvider provider) {
    return Card(
      elevation: 4,
      child: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Row(
          mainAxisAlignment: MainAxisAlignment.spaceEvenly,
          children: [
            Expanded(
              child: ElevatedButton(
                onPressed: () async {
                  bool success = await provider.approveUser(user.userId!);
                  if (success && context.mounted) {
                    ScaffoldMessenger.of(context).showSnackBar(
                      const SnackBar(
                        content: Text('Utilisateur approuvé avec succès'),
                        backgroundColor: Colors.green,
                      ),
                    );
                    Navigator.pop(context);
                  } else if (context.mounted) {
                    ScaffoldMessenger.of(context).showSnackBar(
                      const SnackBar(
                        content: Text('Erreur lors de l\'approbation'),
                        backgroundColor: Colors.red,
                      ),
                    );
                  }
                },
                style: ElevatedButton.styleFrom(
                  backgroundColor: Colors.green,
                  foregroundColor: Colors.white,
                ),
                child: const Text('Valider'),
              ),
            ),
            const SizedBox(width: 16),
            Expanded(
              child: ElevatedButton(
                onPressed: () async {
                  bool success = await provider.rejectUser(user.userId!);
                  if (success && context.mounted) {
                    ScaffoldMessenger.of(context).showSnackBar(
                      const SnackBar(
                        content: Text('Utilisateur rejeté avec succès'),
                        backgroundColor: Colors.red,
                      ),
                    );
                    Navigator.pop(context);
                  } else if (context.mounted) {
                    ScaffoldMessenger.of(context).showSnackBar(
                      const SnackBar(
                        content: Text('Erreur lors du rejet'),
                        backgroundColor: Colors.red,
                      ),
                    );
                  }
                },
                style: ElevatedButton.styleFrom(
                  backgroundColor: Colors.red,
                  foregroundColor: Colors.white,
                ),
                child: const Text('Rejeter'),
              ),
            ),
          ],
        ),
      ),
    );
  }

  Widget _buildInfoRow(String label, String value) {
    return Padding(
      padding: const EdgeInsets.symmetric(vertical: 4.0),
      child: Row(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          SizedBox(
            width: 120,
            child: Text(
              label,
              style: const TextStyle(
                fontWeight: FontWeight.bold,
              ),
            ),
          ),
          Expanded(
            child: Text(
              value.isNotEmpty ? value : 'Non renseigné',
              style: const TextStyle(
                color: Colors.black87,
              ),
            ),
          ),
        ],
      ),
    );
  }

  String _getRoleLabel(String role) {
    switch (role) {
      case 'JOUEUR':
        return 'Joueur';
      case 'ENCADRANT':
        return 'Encadrant';
      case 'ADHERENT':
        return 'Adhérent';
      case 'ADMIN':
        return 'Administrateur';
      default:
        return role;
    }
  }

  String _getStatusLabel(String status) {
    switch (status) {
      case 'PENDING':
        return 'En attente';
      case 'APPROVED':
        return 'Approuvé';
      case 'REJECTED':
        return 'Rejeté';
      default:
        return status;
    }
  }
}