class PendingUserDetails {
  final int? userId;
  final String email;
  final String role;
  final String status;
  final String createdAt;
  final Profile profile;

  PendingUserDetails({
    this.userId,
    required this.email,
    required this.role,
    required this.status,
    required this.createdAt,
    required this.profile,
  });

  factory PendingUserDetails.fromJson(Map<String, dynamic> json) {
    return PendingUserDetails(
      userId: json['userId'],
      email: json['email'] ?? '',
      role: json['role'] ?? '',
      status: json['status'] ?? '',
      createdAt: json['createdAt'] != null 
          ? json['createdAt'].toString() 
          : DateTime.now().toIso8601String(),
      profile: Profile.fromJson(json['profile'] ?? {}),
    );
  }

  Map<String, dynamic> toJson() {
    return {
      'userId': userId,
      'email': email,
      'role': role,
      'status': status,
      'createdAt': createdAt,
      'profile': profile.toJson(),
    };
  }
}

class Profile {
  final String? nom;
  final String? prenom;
  final String? dateNaissance;
  final String? telephone;

  // JOUEUR specific fields
  final String? matricule;
  final String? lieuNaissance;
  final String? cinParent;
  final String? telephoneParent;
  final String? categorie;
  final String? numeroCategorie;
  final String? photo;

  // ENCADRANT specific fields
  final String? cin;
  final String? diplomes;
  final double? salaire;
  final String? dateAdmission;
  final String? fichePaiement;

  // ADHERENT specific fields
  final String? emailContact;

  Profile({
    this.nom,
    this.prenom,
    this.dateNaissance,
    this.telephone,
    this.matricule,
    this.lieuNaissance,
    this.cinParent,
    this.telephoneParent,
    this.categorie,
    this.numeroCategorie,
    this.photo,
    this.cin,
    this.diplomes,
    this.salaire,
    this.dateAdmission,
    this.fichePaiement,
    this.emailContact,
  });

  factory Profile.fromJson(Map<String, dynamic> json) {
    return Profile(
      nom: json['nom'],
      prenom: json['prenom'],
      dateNaissance: json['dateNaissance'],
      telephone: json['telephone'],
      matricule: json['matricule'],
      lieuNaissance: json['lieuNaissance'],
      cinParent: json['cinParent'],
      telephoneParent: json['telephoneParent'],
      categorie: json['categorie'],
      numeroCategorie: json['numeroCategorie'],
      photo: json['photo'],
      cin: json['cin'],
      diplomes: json['diplomes'],
      salaire: json['salaire']?.toDouble(),
      dateAdmission: json['dateAdmission'],
      fichePaiement: json['fichePaiement'],
      emailContact: json['emailContact'],
    );
  }

  Map<String, dynamic> toJson() {
    return {
      'nom': nom,
      'prenom': prenom,
      'dateNaissance': dateNaissance,
      'telephone': telephone,
      'matricule': matricule,
      'lieuNaissance': lieuNaissance,
      'cinParent': cinParent,
      'telephoneParent': telephoneParent,
      'categorie': categorie,
      'numeroCategorie': numeroCategorie,
      'photo': photo,
      'cin': cin,
      'diplomes': diplomes,
      'salaire': salaire,
      'dateAdmission': dateAdmission,
      'fichePaiement': fichePaiement,
      'emailContact': emailContact,
    };
  }
}