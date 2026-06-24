package com.bonheur.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> home() {
        String html = """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>ECS CI/CD Lab</title>
                    <style>
                        * { margin: 0; padding: 0; box-sizing: border-box; }
                        body {
                            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
                            background: #0d1117;
                            color: #e6edf3;
                            display: flex;
                            align-items: center;
                            justify-content: center;
                            min-height: 100vh;
                        }
                        .card {
                            background: #161b22;
                            border: 1px solid #30363d;
                            border-radius: 12px;
                            padding: 48px 64px;
                            text-align: center;
                            max-width: 480px;
                        }
                        .badge {
                            display: inline-block;
                            background: #1f6feb;
                            color: #fff;
                            font-size: 12px;
                            font-weight: 600;
                            letter-spacing: 0.08em;
                            text-transform: uppercase;
                            padding: 4px 12px;
                            border-radius: 20px;
                            margin-bottom: 24px;
                        }
                        h1 {
                            font-size: 2rem;
                            font-weight: 700;
                            margin-bottom: 8px;
                        }
                        h2 {
                            font-size: 1.1rem;
                            font-weight: 400;
                            color: #8b949e;
                            margin-bottom: 32px;
                        }
                        .meta {
                            font-size: 13px;
                            color: #6e7681;
                            line-height: 1.8;
                        }
                        .meta span { color: #58a6ff; }
                    </style>
                </head>
                <body>
                    <div class="card">
                        <div class="badge">AWS ECS Fargate</div>
                        <h1>Bonheur Mahoro</h1>
                        <h2>Lab 1: ECS CI/CD</h2>
                        <p class="meta">
                            Running on <span>Amazon ECS Fargate</span><br>
                            Deployed via <span>CodeDeploy Blue/Green</span><br>
                            Image built by <span>GitHub Actions (OIDC)</span>
                        </p>
                    </div>
                </body>
                </html>
                """;
        return ResponseEntity.ok(html);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }
}
