class NotificationModel {
  final int? id;
  final String message;
  final bool read;
  final String createdAt;
  final int? userId;

  NotificationModel({
    this.id,
    required this.message,
    required this.read,
    required this.createdAt,
    this.userId,
  });

  factory NotificationModel.fromJson(Map<String, dynamic> json) {
    return NotificationModel(
      id: json['id'],
      message: json['message'] ?? '',
      read: json['read'] ?? false,
      createdAt: json['createdAt'] != null 
          ? json['createdAt'].toString() 
          : DateTime.now().toIso8601String(),
      userId: json['user']?['id'],
    );
  }

  NotificationModel copyWith({bool? read}) {
    return NotificationModel(
      id: id,
      message: message,
      read: read ?? this.read,
      createdAt: createdAt,
      userId: userId,
    );
  }

  Map<String, dynamic> toJson() {
    return {
      'id': id,
      'message': message,
      'read': read,
      'createdAt': createdAt,
      'user': {'id': userId},
    };
  }
}