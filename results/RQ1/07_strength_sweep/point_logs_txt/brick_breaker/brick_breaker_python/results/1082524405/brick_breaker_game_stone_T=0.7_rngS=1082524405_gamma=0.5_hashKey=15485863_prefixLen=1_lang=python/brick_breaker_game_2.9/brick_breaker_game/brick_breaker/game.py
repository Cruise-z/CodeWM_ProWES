"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, updates game state,
and coordinates interactions between game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game loop, handles user input,
    updates game objects, and manages game rules.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks (example layout)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)
        
        # Game state
        self.score: Score = Score()
        self.running: bool = True
        self.clock = pygame.time.Clock()
        
    def handle_events(self) -> None:
        """Handle pygame events including user input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
        # Handle continuous key presses for paddle movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Keep paddle within screen bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
    def update(self) -> None:
        """Update game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Handle ball collisions
        # Wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(100)  # Add points for destroying a brick
                
        # Check if ball is out of bounds (lose life)
        if self.ball.rect.bottom > self.screen_height:
            self.score.lose_life()
            if not self.score.is_game_over():
                # Reset ball position
                self.ball.rect.x = self.screen_width // 2
                self.ball.rect.y = self.screen_height // 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0
            else:
                self.running = False
                
        # Check win condition
        if all(brick.destroyed for brick in self.bricks):
            self.running = False
            
    def render(self) -> None:
        """Render all game objects to the screen."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()
        
    def run(self) -> None:
        """Main game loop."""
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            self.clock.tick(60)  # 60 FPS
            
        # Quit pygame
        pygame.quit()