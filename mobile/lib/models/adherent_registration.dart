class AdherentRegistration {
  final String? matricule;
  final String nom;
  final String prenom;
  final String dateNaissance;
  final String telephone;
  final String email;
  final String? photo;

  AdherentRegistration({
    this.matricule,
    required this.nom,
    required this.prenom,
    required this.dateNaissance,
    required this.telephone,
    required this.email,
    this.photo,
  });

  Map<String, dynamic> toJson() {
    final Map<String, dynamic> data = <String, dynamic>{};
    if (matricule != null) {
      data['matricule'] = matricule;
    }
    data['nom'] = nom;
    data['prenom'] = prenom;
    data['dateNaissance'] = dateNaissance;
    data['telephone'] = telephone;
    data['email'] = email;
    if (photo != null) {
      data['photo'] = photo;
    }
    return data;
  }
}