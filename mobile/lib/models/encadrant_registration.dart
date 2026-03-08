class EncadrantRegistration {
  final String matricule;
  final String nom;
  final String prenom;
  final String dateNaissance;
  final String cin;
  final String diplomes;
  final double salaire;
  final String dateAdmission;
  final String? photo;

  EncadrantRegistration({
    required this.matricule,
    required this.nom,
    required this.prenom,
    required this.dateNaissance,
    required this.cin,
    required this.diplomes,
    required this.salaire,
    required this.dateAdmission,
    this.photo,
  });

  Map<String, dynamic> toJson() {
    final Map<String, dynamic> data = <String, dynamic>{};
    data['matricule'] = matricule;
    data['nom'] = nom;
    data['prenom'] = prenom;
    data['dateNaissance'] = dateNaissance;
    data['cin'] = cin;
    data['diplomes'] = diplomes;
    data['salaire'] = salaire;
    data['dateAdmission'] = dateAdmission;
    if (photo != null) {
      data['photo'] = photo;
    }
    return data;
  }
}