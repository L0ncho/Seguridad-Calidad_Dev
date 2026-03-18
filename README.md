Compilacion del proyecto (Backend)
./mvnw clean package -DskipTests (para dejar los test de lado )

Levantamiento con Docker
docker-compose up --build

Prueba de conectividad
curl -k -X POST https://localhost/login -d "user=admin&encryptedPass=admin123"   -- aqui depende del user y pass que cada uno haaya colocado 

Acceso a rutas privadas
curl -k -X GET https://localhost/api/privada/pacientes -H "Authorization: Bearer <SU_TOKEN_AQUÍ>" --aqui se ocupa el token obtenido en el paso anterior para consultar los datos a la DB de MySQL
