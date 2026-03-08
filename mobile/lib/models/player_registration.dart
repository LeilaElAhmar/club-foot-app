class PlayerRegistration {
  final String matricule;
  final String nom;
  final String prenom;
  final String dateNaissance;
  final String lieuNaissance;
  final String email;
  final String telephone;
  final String cinParent;
  final String telephoneParent;
  final String categorie;
  final String numeroCategorie;
  final String? photo;

  PlayerRegistration({
    required this.matricule,
    required this.nom,
    required this.prenom,
    required this.dateNaissance,
    required this.lieuNaissance,
    required this.email,
    required this.telephone,
    required this.cinParent,
    required this.telephoneParent,
    required this.categorie,
    required this.numeroCategorie,
    this.photo,
  });

  Map<String, dynamic> toJson() {
    final Map<String, dynamic> data = <String, dynamic>{};
    data['matricule'] = matricule;
    data['nom'] = nom;
    data['prenom'] = prenom;
    data['dateNaissance'] = dateNaissance;
    data['lieuNaissance'] = lieuNaissance;
    data['email'] = email;
    data['telephone'] = telephone;
    data['cinParent'] = cinParent;
    data['telephoneParent'] = telephoneParent;
    data['categorie'] = categorie;
    data['numeroCategorie'] = numeroCategorie;
    if (photo != null) {
      data['photo'] = photo;
    }
    return data;
  }
}