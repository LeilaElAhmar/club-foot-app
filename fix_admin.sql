-- Mettre à jour l'admin avec statut APPROVED et mot de passe encodé
-- Mot de passe: admin123

UPDATE users 
SET status = 'APPROVED',
    password = '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO',
    role = 'ADMIN',
    actif = true
WHERE email = 'admin@club.com';

-- Vérifier que l'admin est bien mis à jour
SELECT id, email, role, status, actif FROM users WHERE email = 'admin@club.com';
