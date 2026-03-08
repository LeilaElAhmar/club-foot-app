import 'package:flutter/material.dart';
import '../models/pending_user_model.dart';
import '../services/api_service.dart';

class AdminProvider with ChangeNotifier {
  List<PendingUserDetails> _users = [];
  bool _isLoading = false;

  List<PendingUserDetails> get users => _users;
  bool get isLoading => _isLoading;

  Future<bool> approveUser(int userId) async {
    try {
      await ApiService.approveUser(userId);

      _users.removeWhere((user) => user.userId == userId);
      notifyListeners();

      return true;
    } catch (e) {
      debugPrint('Error approving user: $e');
      return false;
    }
  }

  Future<bool> rejectUser(int userId) async {
    try {
      await ApiService.rejectUser(userId);

      _users.removeWhere((user) => user.userId == userId);
      notifyListeners();

      return true;
    } catch (e) {
      debugPrint('Error rejecting user: $e');
      return false;
    }
  }
  Future<void> fetchAllUsers() async {
  _isLoading = true;
  notifyListeners();

  try {
    _users = await ApiService.getAllUsersWithDetails();

    print("UTILISATEURS RECUS: ${_users.length}");
    print(_users); // 👈 IMPORTANT

  } catch (e) {
    debugPrint('Error fetching users: $e');
  } finally {
    _isLoading = false;
    notifyListeners();
  }
}

}