"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import detect_collision, detect_brick_collision, resolve_ball_paddle_collision, resolve_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities.
    
    This class handles the main game loop, updates game state, and manages
    interactions between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width (int): The width of the game screen. Defaults to 800.
            screen_height (int): The height of the game screen. Defaults to 600.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score tracking
        self.score = Score(len(self.bricks))
        
        # Game state
        self.running = False
        self.lives = 3
        self.game_over = False
        self.winner = False
        
        # Setup pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """Run the main game loop."""
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            if not self.game_over and not self.winner:
                self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """Update game state including positions and collisions."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        self._ai_paddle_movement()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check win condition
        if self.score.is_winner():
            self.winner = True
        
        # Check lose condition
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.set_position(self.screen_width // 2, self.screen_height // 2)
                self.ball.set_velocity(3.0, -3.0)

    def _ai_paddle_movement(self) -> None:
        """Simple AI to move the paddle towards the ball."""
        paddle_center = self.paddle.x + self.paddle.width / 2
        ball_center = self.ball.x
        
        if paddle_center < ball_center - 5:
            self.paddle.move(1)  # Move right
        elif paddle_center > ball_center + 5:
            self.paddle.move(-1)  # Move left

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and paddle collision
        if detect_collision(self.ball, self.paddle):
            resolve_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and detect_brick_collision(self.ball, brick):
                resolve_ball_brick_collision(self.ball, brick)
                self.score.update()
                break  # Only handle one collision per frame for simplicity

    def _render(self) -> None:
        """Render the game state to the screen."""
        # Fill background
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        paddle_rect = pygame.Rect(
            self.paddle.x,
            self.paddle.y,
            self.paddle.width,
            self.paddle.height
        )
        pygame.draw.rect(self.screen, (0, 255, 0), paddle_rect)
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = pygame.Rect(
                    brick.x,
                    brick.y,
                    brick.width,
                    brick.height
                )
                pygame.draw.rect(self.screen, (255, 0, 0), brick_rect)
        
        # Draw score and lives
        font = pygame.font.SysFont(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Draw game over or winner message
        if self.game_over:
            game_over_font = pygame.font.SysFont(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 0, 0))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        elif self.winner:
            winner_font = pygame.font.SysFont(None, 72)
            winner_text = winner_font.render("YOU WIN!", True, (0, 255, 0))
            text_rect = winner_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(winner_text, text_rect)
        
        # Update display
        pygame.display.flip()