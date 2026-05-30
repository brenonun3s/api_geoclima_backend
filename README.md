# 🌦️ GeoClima API (Backend for Frontend - BFF)

Microsserviço desenvolvido para atuar como uma camada de **Backend for Frontend (BFF)**, intermediando de forma segura e eficiente a comunicação entre o aplicativo móvel **GeoClima** e o serviço meteorológico da OpenWeatherMap.

A API centraliza regras de negócio, protege credenciais sensíveis e otimiza o volume de dados trafegados para os dispositivos móveis.

Projeto acadêmico desenvolvido para o curso de **Sistemas de Informação da UniSales**.

---

## 🏗️ Arquitetura e Tecnologias

### Backend

* Java 17+
* Spring Boot 3+
* Spring Web
* Spring RestClient
* Java Streams API

### Infraestrutura

* Docker
* Docker Compose
* VPS Linux Ubuntu

### Integrações

* OpenWeatherMap API

---

## 🔒 Diferenciais Técnicos e Segurança

### Arquitetura BFF (Backend for Frontend)

O aplicativo GeoClima não realiza chamadas diretas para serviços externos.

Toda a comunicação é intermediada pelo backend, proporcionando:

* Maior segurança;
* Controle centralizado das integrações;
* Facilidade de manutenção;
* Possibilidade de troca de provedores meteorológicos sem impactar o aplicativo.

### Otimização de Dados

As respostas da OpenWeatherMap contêm uma grande quantidade de informações desnecessárias para o aplicativo.

O backend é responsável por:

* Filtrar os dados relevantes;
* Realizar o mapeamento para DTOs específicos;
* Reduzir o tamanho das respostas enviadas ao dispositivo móvel.

Benefícios:

* Menor consumo de internet;
* Melhor desempenho do aplicativo;
* Menor uso de processamento e memória.

### Proteção de Credenciais

A chave da API meteorológica não é exposta ao aplicativo.

O gerenciamento é realizado através de:

* Variáveis de ambiente;
* Arquivo `.env`;
* Injeção em tempo de execução nos containers Docker.

Dessa forma, evita-se a exposição de credenciais no código-fonte e reduz-se o risco de engenharia reversa.

---

## 🌐 Endpoint Disponível

### Consultar Clima Atual e Previsão

```http
GET /api/v1/weather
```

### Parâmetros de Consulta

| Parâmetro | Tipo   | Obrigatório | Exemplo  |
| --------- | ------ | ----------- | -------- |
| city      | String | Não         | Vitoria  |
| lat       | Double | Não         | -20.3155 |
| lon       | Double | Não         | -40.3128 |

### Regras de Utilização

É obrigatório informar:

* `city`

ou

* `lat` e `lon`

Caso contrário, a API retornará:

```http
400 Bad Request
```

---

### Exemplo de Resposta

```json
{
  "cidade": "Vitória",
  "temperaturaAtual": 28.99,
  "sensacaoTermica": 33.47,
  "umidade": 74,
  "descricao": "céu limpo",
  "previsaoSemanal": [
    {
      "dataHora": "2026-05-19",
      "temperatura": 25.3,
      "descricao": "nublado"
    },
    {
      "dataHora": "2026-05-20",
      "temperatura": 23.07,
      "descricao": "nublado"
    },
    {
      "dataHora": "2026-05-21",
      "temperatura": 23.09,
      "descricao": "nublado"
    },
    {
      "dataHora": "2026-05-22",
      "temperatura": 22.49,
      "descricao": "chuva leve"
    },
    {
      "dataHora": "2026-05-23",
      "temperatura": 21.86,
      "descricao": "chuva leve"
    }
  ]
}
```

---

## 🚀 Estrutura de Deploy e Produção

### Dockerfile Multi-Stage

O processo de build é dividido em duas etapas:

#### Build

Responsável por:

* Compilar o código-fonte;
* Executar o empacotamento da aplicação;
* Gerar o artefato `.jar`.

#### Runtime

Executado em uma imagem JRE Alpine minimalista para:

* Reduzir o tamanho final da imagem;
* Melhorar o desempenho;
* Diminuir o consumo de recursos na VPS.

---

### Docker Compose

A aplicação é orquestrada utilizando Docker Compose com políticas de reinicialização automática:

```yaml
restart: unless-stopped
```

Benefícios:

* Recuperação automática após falhas;
* Inicialização após reinicialização do servidor;
* Menor necessidade de manutenção manual.

---

### Gerenciamento de Configurações

As informações sensíveis são armazenadas em um arquivo:

```bash
.env
```

Exemplo:

```env
OPENWEATHER_API_KEY=sua-chave-aqui
```

A chave é carregada dinamicamente para o container durante a execução da aplicação.

---

## 📱 Sobre o GeoClima

O **GeoClima** é um aplicativo de previsão meteorológica desenvolvido para fornecer informações climáticas de forma rápida, segura e otimizada.

Utilizando geolocalização e integração com serviços meteorológicos externos, o aplicativo oferece:

* Consulta climática por cidade;
* Consulta por coordenadas geográficas (GPS);
* Temperatura atual;
* Sensação térmica;
* Umidade do ar;
* Condições climáticas;
* Previsão para os próximos dias.

---

## 📌 Objetivos do Projeto

O projeto foi desenvolvido aplicando conceitos de:

* Arquitetura Backend for Frontend (BFF);
* Microsserviços;
* APIs REST;
* Dockerização;
* Segurança de credenciais;
* Consumo de APIs externas;
* Boas práticas de desenvolvimento com Spring Boot.

O resultado é uma solução escalável, segura e preparada para atender aplicações móveis modernas.
