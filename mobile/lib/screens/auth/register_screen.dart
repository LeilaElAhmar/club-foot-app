import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import 'package:image_picker/image_picker.dart';
import 'dart:io';
import '../../core/theme/app_theme.dart';
import '../../models/models.dart';
import '../../providers/auth_provider.dart';

class RegisterScreen extends StatefulWidget {
  const RegisterScreen({super.key});

  @override
  State<RegisterScreen> createState() => _RegisterScreenState();
}

class _RegisterScreenState extends State<RegisterScreen> {
  final _formKey = GlobalKey<FormState>();
  final _emailController = TextEditingController();
  final _passwordController = TextEditingController();
  final _nomController = TextEditingController();
  final _prenomController = TextEditingController();
  final _telephoneController = TextEditingController();
  final _matriculeController = TextEditingController();
  final _dateNaissanceController = TextEditingController();
  final _lieuNaissanceController = TextEditingController();
  final _cinParentController = TextEditingController();
  final _telephoneParentController = TextEditingController();
  final _cinController = TextEditingController();
  final _diplomesController = TextEditingController();
  final _salaireController = TextEditingController();
  final _dateAdmissionController = TextEditingController();
  bool _obscurePassword = true;

  String _selectedRole = 'INSCRIT';
  String _selectedCategorie = 'U7';
  String? _selectedPhoto;
  File? _imageFile;

  // Controllers for dynamic form fields based on role
  late TextEditingController _dynamicNomController;
  late TextEditingController _dynamicPrenomController;
  late TextEditingController _dynamicEmailController;
  late TextEditingController _dynamicTelephoneController;

  @override
  void initState() {
    super.initState();
    _initializeControllers();
  }

  void _initializeControllers() {
    _dynamicNomController = _nomController;
    _dynamicPrenomController = _prenomController;
    _dynamicEmailController = _emailController;
    _dynamicTelephoneController = _telephoneController;
  }



  @override
  void dispose() {
    _emailController.dispose();
    _passwordController.dispose();
    _nomController.dispose();
    _prenomController.dispose();
    _telephoneController.dispose();
    _matriculeController.dispose();
    _dateNaissanceController.dispose();
    _lieuNaissanceController.dispose();
    _cinParentController.dispose();
    _telephoneParentController.dispose();
    _cinController.dispose();
    _diplomesController.dispose();
    _salaireController.dispose();
    _dateAdmissionController.dispose();
    super.dispose();
  }

  Future<void> _handleRegister() async {
    if (_formKey.currentState!.validate()) {
      try {
        Map<String, dynamic> registrationData;
        String role = _selectedRole;
        
        switch (role) {
          case 'JOUEUR':
            registrationData = {
              'email': _dynamicEmailController.text,
              'password': _passwordController.text,
              'nom': _dynamicNomController.text,
              'prenom': _dynamicPrenomController.text,
              'telephone': _dynamicTelephoneController.text,
              'role': role,
              'matricule': _matriculeController.text,
              'dateNaissance': _dateNaissanceController.text,
              'lieuNaissance': _lieuNaissanceController.text,
              'cinParent': _cinParentController.text,
              'telephoneParent': _telephoneParentController.text,
              'categorie': _selectedCategorie,
              'numeroCategorie': "1", // This could be a form field if needed
            };
            break;
          case 'ENCADRANT':
            registrationData = {
              'email': _dynamicEmailController.text,
              'password': _passwordController.text,
              'nom': _dynamicNomController.text,
              'prenom': _dynamicPrenomController.text,
              'telephone': _dynamicTelephoneController.text,
              'role': role,
              'matricule': _matriculeController.text,
              'dateNaissance': _dateNaissanceController.text,
              'cin': _cinController.text,
              'diplomes': _diplomesController.text,
              'salaire': double.tryParse(_salaireController.text) ?? 0.0,
              'dateAdmission': _dateAdmissionController.text,
            };
            break;
          case 'ADHERENT':
            registrationData = {
              'email': _dynamicEmailController.text,
              'password': _passwordController.text,
              'nom': _dynamicNomController.text,
              'prenom': _dynamicPrenomController.text,
              'telephone': _dynamicTelephoneController.text,
              'role': role,
              'matricule': _matriculeController.text.isNotEmpty ? _matriculeController.text : null,
              'dateNaissance': _dateNaissanceController.text,
            };
            break;
          default:
            // For INSCRIT and other roles, just register as a basic user
            registrationData = {
              'email': _dynamicEmailController.text,
              'password': _passwordController.text,
              'nom': _dynamicNomController.text,
              'prenom': _dynamicPrenomController.text,
              'telephone': _dynamicTelephoneController.text,
              'role': role,
            };
        }

        // Send registration request
        final authProvider = context.read<AuthProvider>();
        final success = await authProvider.registerWithRole(registrationData);

        if (success && mounted) {
          ScaffoldMessenger.of(context).showSnackBar(
            const SnackBar(
              content: Text('Inscription réussie! Vous pouvez maintenant vous connecter'),
              backgroundColor: Colors.green,
            ),
          );
          Navigator.pop(context);
        } else if (mounted) {
          ScaffoldMessenger.of(context).showSnackBar(
            SnackBar(
              content: Text(authProvider.error ?? 'Erreur d\'inscription'),
              backgroundColor: Colors.red,
            ),
          );
        }
      } catch (e) {
        if (mounted) {
          ScaffoldMessenger.of(context).showSnackBar(
            const SnackBar(
              content: Text('Une erreur inattendue est survenue'),
              backgroundColor: Colors.red,
            ),
          );
        }
      }
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('REJOINDRE MAS DE FÈS'),
      ),
      body: Container(
        decoration: BoxDecoration(
          gradient: AppTheme.getGradient(context),
        ),
        child: SafeArea(
          child: SingleChildScrollView(
            padding: const EdgeInsets.all(24.0),
            child: Form(
              key: _formKey,
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.stretch,
                children: [
                  // MAS Logo
                  Center(
                    child: Container(
                      width: 120,
                      height: 120,
                      decoration: BoxDecoration(
                        color: Colors.white,
                        shape: BoxShape.circle,
                        boxShadow: [
                          BoxShadow(
                            color: AppTheme.masYellow.withOpacity(0.5),
                            blurRadius: 20,
                            spreadRadius: 5,
                          ),
                        ],
                      ),
                      padding: const EdgeInsets.all(8),
                      child: ClipOval(
                        child: Image.asset(
                          'assets/images/mas_logo.png',
                          fit: BoxFit.contain,
                        ),
                      ),
                    ),
                  ),
                  const SizedBox(height: 32),
                  
                  // Role Selection
                  const Text(
                    'Sélectionnez votre rôle:',
                    style: TextStyle(
                      color: Colors.white,
                      fontSize: 16,
                      fontWeight: FontWeight.bold,
                    ),
                  ),
                  const SizedBox(height: 8),
                  DropdownButtonFormField<String>(
                    initialValue: _selectedRole,
                    decoration: InputDecoration(
                      filled: true,
                      fillColor: Colors.white.withOpacity(0.2),
                      border: OutlineInputBorder(
                        borderRadius: BorderRadius.circular(10),
                        borderSide: BorderSide.none,
                      ),
                      contentPadding: const EdgeInsets.symmetric(horizontal: 16, vertical: 14),
                      prefixIcon: const Icon(Icons.supervisor_account, color: AppTheme.masYellow),
                    ),
                    dropdownColor: AppTheme.masGray,
                    style: const TextStyle(color: Colors.white),
                    items: ['INSCRIT', 'JOUEUR', 'ENCADRANT', 'ADHERENT']
                        .map((role) => DropdownMenuItem(
                      value: role,
                      child: Text(role),
                    ))
                        .toList(),
                    onChanged: (String? newValue) {
                      setState(() {
                        _selectedRole = newValue ?? 'INSCRIT';
                      });
                    },
                  ),
                  const SizedBox(height: 24),
                  
                  // Common fields (always visible)
                  TextFormField(
                    controller: _dynamicNomController,
                    style: const TextStyle(color: Colors.white),
                    decoration: const InputDecoration(
                      labelText: 'Nom',
                      prefixIcon: Icon(Icons.person, color: AppTheme.masYellow),
                    ),
                    validator: (value) {
                      if (value == null || value.isEmpty) {
                        return 'Veuillez entrer votre nom';
                      }
                      return null;
                    },
                  ),
                  const SizedBox(height: 16),
                  
                  TextFormField(
                    controller: _dynamicPrenomController,
                    style: const TextStyle(color: Colors.white),
                    decoration: const InputDecoration(
                      labelText: 'Prénom',
                      prefixIcon: Icon(Icons.person_outline, color: AppTheme.masYellow),
                    ),
                    validator: (value) {
                      if (value == null || value.isEmpty) {
                        return 'Veuillez entrer votre prénom';
                      }
                      return null;
                    },
                  ),
                  const SizedBox(height: 16),
                  
                  TextFormField(
                    controller: _dynamicEmailController,
                    style: const TextStyle(color: Colors.white),
                    decoration: const InputDecoration(
                      labelText: 'Email',
                      prefixIcon: Icon(Icons.email, color: AppTheme.masYellow),
                    ),
                    keyboardType: TextInputType.emailAddress,
                    validator: (value) {
                      if (value == null || value.isEmpty) {
                        return 'Veuillez entrer votre email';
                      }
                      if (!value.contains('@')) {
                        return 'Email invalide';
                      }
                      return null;
                    },
                  ),
                  const SizedBox(height: 16),
                  
                  TextFormField(
                    controller: _dynamicTelephoneController,
                    style: const TextStyle(color: Colors.white),
                    decoration: const InputDecoration(
                      labelText: 'Téléphone',
                      prefixIcon: Icon(Icons.phone, color: AppTheme.masYellow),
                    ),
                    keyboardType: TextInputType.phone,
                  ),
                  const SizedBox(height: 16),
                  
                  TextFormField(
                    controller: _passwordController,
                    style: const TextStyle(color: Colors.white),
                    decoration: InputDecoration(
                      labelText: 'Mot de passe',
                      prefixIcon: const Icon(Icons.lock, color: AppTheme.masYellow),
                      suffixIcon: IconButton(
                        icon: Icon(
                          _obscurePassword
                              ? Icons.visibility_off
                              : Icons.visibility,
                          color: Colors.white70,
                        ),
                        onPressed: () {
                          setState(() {
                            _obscurePassword = !_obscurePassword;
                          });
                        },
                      ),
                    ),
                    obscureText: _obscurePassword,
                    validator: (value) {
                      if (value == null || value.isEmpty) {
                        return 'Veuillez entrer un mot de passe';
                      }
                      if (value.length < 6) {
                        return 'Le mot de passe doit contenir au moins 6 caractères';
                      }
                      return null;
                    },
                  ),
                  const SizedBox(height: 24),
                  
                  // Role-specific fields
                  if (_selectedRole == 'JOUEUR') ...[
                    TextFormField(
                      controller: _matriculeController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'Matricule',
                        prefixIcon: Icon(Icons.badge, color: AppTheme.masYellow),
                      ),
                    ),
                    const SizedBox(height: 16),
                    TextFormField(
                      controller: _dateNaissanceController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'Date de naissance',
                        prefixIcon: Icon(Icons.cake, color: AppTheme.masYellow),
                      ),
                      readOnly: true,
                      onTap: () async {
                        DateTime? pickedDate = await showDatePicker(
                          context: context,
                          initialDate: DateTime.now(),
                          firstDate: DateTime(1900),
                          lastDate: DateTime.now(),
                        );
                        if (pickedDate != null) {
                          _dateNaissanceController.text = '${pickedDate.year}-${pickedDate.month.toString().padLeft(2, '0')}-${pickedDate.day.toString().padLeft(2, '0')}';
                        }
                      },
                    ),
                    const SizedBox(height: 16),
                    TextFormField(
                      controller: _lieuNaissanceController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'Lieu de naissance',
                        prefixIcon: Icon(Icons.location_on, color: AppTheme.masYellow),
                      ),
                    ),
                    const SizedBox(height: 16),
                    TextFormField(
                      controller: _cinParentController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'CIN Parent',
                        prefixIcon: Icon(Icons.card_membership, color: AppTheme.masYellow),
                      ),
                    ),
                    const SizedBox(height: 16),
                    TextFormField(
                      controller: _telephoneParentController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'Téléphone Parent',
                        prefixIcon: Icon(Icons.phone_android, color: AppTheme.masYellow),
                      ),
                      keyboardType: TextInputType.phone,
                    ),
                    const SizedBox(height: 16),
                    DropdownButtonFormField<String>(
                      initialValue: _selectedCategorie,
                      decoration: InputDecoration(
                        filled: true,
                        fillColor: Colors.white.withOpacity(0.2),
                        border: OutlineInputBorder(
                          borderRadius: BorderRadius.circular(10),
                          borderSide: BorderSide.none,
                        ),
                        contentPadding: const EdgeInsets.symmetric(horizontal: 16, vertical: 14),
                        prefixIcon: const Icon(Icons.category, color: AppTheme.masYellow),
                      ),
                      dropdownColor: AppTheme.masGray,
                      style: const TextStyle(color: Colors.white),
                      items: ['U7', 'U9', 'U11', 'U13', 'U15', 'U17']
                          .map((cat) => DropdownMenuItem(
                        value: cat,
                        child: Text(cat),
                      ))
                          .toList(),
                      onChanged: (String? newValue) {
                        setState(() {
                          _selectedCategorie = newValue ?? 'U7';
                        });
                      },
                    ),
                    const SizedBox(height: 16),
                  ],
                  
                  if (_selectedRole == 'ENCADRANT') ...[
                    TextFormField(
                      controller: _matriculeController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'Matricule',
                        prefixIcon: Icon(Icons.badge, color: AppTheme.masYellow),
                      ),
                    ),
                    const SizedBox(height: 16),
                    TextFormField(
                      controller: _dateNaissanceController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'Date de naissance',
                        prefixIcon: Icon(Icons.cake, color: AppTheme.masYellow),
                      ),
                      readOnly: true,
                      onTap: () async {
                        DateTime? pickedDate = await showDatePicker(
                          context: context,
                          initialDate: DateTime.now(),
                          firstDate: DateTime(1900),
                          lastDate: DateTime.now(),
                        );
                        if (pickedDate != null) {
                          _dateNaissanceController.text = '${pickedDate.year}-${pickedDate.month.toString().padLeft(2, '0')}-${pickedDate.day.toString().padLeft(2, '0')}';
                        }
                      },
                    ),
                    const SizedBox(height: 16),
                    TextFormField(
                      controller: _cinController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'CIN',
                        prefixIcon: Icon(Icons.card_membership, color: AppTheme.masYellow),
                      ),
                    ),
                    const SizedBox(height: 16),
                    TextFormField(
                      controller: _diplomesController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'Diplômes',
                        prefixIcon: Icon(Icons.school, color: AppTheme.masYellow),
                      ),
                    ),
                    const SizedBox(height: 16),
                    TextFormField(
                      controller: _salaireController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'Salaire',
                        prefixIcon: Icon(Icons.attach_money, color: AppTheme.masYellow),
                      ),
                      keyboardType: TextInputType.number,
                    ),
                    const SizedBox(height: 16),
                    TextFormField(
                      controller: _dateAdmissionController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'Date d\'admission',
                        prefixIcon: Icon(Icons.event, color: AppTheme.masYellow),
                      ),
                      readOnly: true,
                      onTap: () async {
                        DateTime? pickedDate = await showDatePicker(
                          context: context,
                          initialDate: DateTime.now(),
                          firstDate: DateTime(1900),
                          lastDate: DateTime.now(),
                        );
                        if (pickedDate != null) {
                          _dateAdmissionController.text = '${pickedDate.year}-${pickedDate.month.toString().padLeft(2, '0')}-${pickedDate.day.toString().padLeft(2, '0')}';
                        }
                      },
                    ),
                    const SizedBox(height: 16),
                  ],
                  
                  if (_selectedRole == 'ADHERENT') ...[
                    TextFormField(
                      controller: _matriculeController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'Matricule',
                        prefixIcon: Icon(Icons.badge, color: AppTheme.masYellow),
                      ),
                    ),
                    const SizedBox(height: 16),
                    TextFormField(
                      controller: _dateNaissanceController,
                      style: const TextStyle(color: Colors.white),
                      decoration: const InputDecoration(
                        labelText: 'Date de naissance',
                        prefixIcon: Icon(Icons.cake, color: AppTheme.masYellow),
                      ),
                      readOnly: true,
                      onTap: () async {
                        DateTime? pickedDate = await showDatePicker(
                          context: context,
                          initialDate: DateTime.now(),
                          firstDate: DateTime(1900),
                          lastDate: DateTime.now(),
                        );
                        if (pickedDate != null) {
                          _dateNaissanceController.text = '${pickedDate.year}-${pickedDate.month.toString().padLeft(2, '0')}-${pickedDate.day.toString().padLeft(2, '0')}';
                        }
                      },
                    ),
                    const SizedBox(height: 16),
                  ],
                  
                  const SizedBox(height: 30),
                  
                  Consumer<AuthProvider>(
                    builder: (context, authProvider, child) {
                      return ElevatedButton(
                        onPressed: authProvider.isLoading
                            ? null
                            : _handleRegister,
                        child: authProvider.isLoading
                            ? const CircularProgressIndicator(
                                color: AppTheme.masBlack,
                                strokeWidth: 3,
                              )
                            : const Text(
                                'S\'INSCRIRE',
                                style: TextStyle(
                                  fontSize: 16,
                                  fontWeight: FontWeight.bold,
                                  letterSpacing: 1.5,
                                ),
                              ),
                      );
                    },
                  ),
                ],
              ),
            ),
          ),
        ),
      ),
    );
  }
}