import 'dart:convert';
import 'package:http/http.dart' as http;

void main() async {
  print('Testing authentication endpoints...');
  
  // Test the login endpoint
  print('\n1. Testing login endpoint:');
  try {
    var loginResponse = await http.post(
      Uri.parse('http://127.0.0.1:8081/api/auth/login'),
      headers: {'Content-Type': 'application/json'},
      body: jsonEncode({
        'email': 'admin@club.com',
        'password': 'password123'
      }),
    );
    
    print('Login Status Code: ${loginResponse.statusCode}');
    print('Login Response Body: ${loginResponse.body}');
    
    if (loginResponse.statusCode == 200) {
      print('✅ Login successful!');
      var data = json.decode(loginResponse.body);
      print('Token: ${data['token']}');
      print('User: ${data['user']['email']}');
    } else {
      print('❌ Login failed with status: ${loginResponse.statusCode}');
    }
  } catch (e) {
    print('❌ Login error: $e');
  }
  
  // Test with test user from data file
  print('\n2. Testing with test user:');
  try {
    var loginResponse = await http.post(
      Uri.parse('http://127.0.0.1:8081/api/auth/login'),
      headers: {'Content-Type': 'application/json'},
      body: jsonEncode({
        'email': 'coach.gamondi@mas.ma',
        'password': 'password123'
      }),
    );
    
    print('Test User Login Status: ${loginResponse.statusCode}');
    print('Test User Response Body: ${loginResponse.body}');
    
    if (loginResponse.statusCode == 200) {
      print('✅ Test user login successful!');
    } else {
      print('❌ Test user login failed');
    }
  } catch (e) {
    print('❌ Test user login error: $e');
  }
  
  // Test the test backend authentication endpoint
  print('\n3. Testing test backend endpoints:');
  try {
    var healthResponse = await http.get(
      Uri.parse('http://127.0.0.1:8081/api/test/health'),
    );
    
    print('Test Health Status: ${healthResponse.statusCode}');
    if (healthResponse.statusCode == 200) {
      print('✅ Test backend is running');
    }
  } catch (e) {
    print('❌ Test backend error: $e');
  }
}