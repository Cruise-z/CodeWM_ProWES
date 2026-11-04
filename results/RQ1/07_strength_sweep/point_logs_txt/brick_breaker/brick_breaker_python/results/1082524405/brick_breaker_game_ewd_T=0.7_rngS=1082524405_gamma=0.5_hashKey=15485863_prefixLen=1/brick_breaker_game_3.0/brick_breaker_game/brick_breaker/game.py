"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from brick_breaker.score import Score


class Game:
    """Main game class that orchestrates the brick breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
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
        
        # Clock for controlling game speed
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = None
        self.paddle = None
        self.bricks = []
        self.score = None
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False
        
        # Initialize game components
        self._initialize_game()

    def _initialize_game(self) -> None:
        """Initialize all game components."""
        # Create ball
        ball_x = self.screen_width // 2
        ball_y = self.screen_height // 2
        self.ball = Ball(ball_x, ball_y)
        
        # Create paddle
        paddle_x = (self.screen_width - 80) // 2
        paddle_y = self.screen_height - 30
        self.paddle = Paddle(paddle_x, paddle_y)
        
        # Create bricks
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = (self.screen_width - brick_padding) // (brick_width + brick_padding)
        rows = 5
        
        for row in range(rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)
        
        # Create score tracker
        self.score = Score()

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state."""
        if self.game_over:
            return
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for now)
        # In a real game, this would be controlled by user input
        # For simplicity, we'll just move it back and forth
        if self.paddle.rect.x <= 0:
            self.paddle.move('right', self.screen_width)
        elif self.paddle.rect.x >= self.screen_width - self.paddle.width:
            self.paddle.move('left', self.screen_width)
        else:
            # Simple AI: move towards the ball
            ball_center_x = self.ball.rect.centerx
            paddle_center_x = self.paddle.rect.centerx
            
            if ball_center_x < paddle_center_x - 10:
                self.paddle.move('left', self.screen_width)
            elif ball_center_x > paddle_center_x + 10:
                self.paddle.move('right', self.screen_width)
        
        # Check collisions
        # Ball with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        
        # Ball with paddle
        if check_collision(self.ball.rect, self.paddle.rect):
            bounce_direction = handle_ball_paddle_collision(self.ball, self.paddle)
            self.ball.bounce(bounce_direction)
        
        # Ball with bricks
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball.rect, brick.get_rect()):
                bounce_direction = handle_ball_brick_collision(self.ball, brick)
                self.ball.bounce(bounce_direction)
                bricks_to_destroy.append(brick)
                break  # Only process one collision per frame for simplicity
                
        # Destroy bricks
        for brick in bricks_to_destroy:
            brick.destroy()
            
        # Update score
        if bricks_to_destroy:
            self.score.update(len(bricks_to_destroy))
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            self.win = True
            self.game_over = True
        
        # Check loss condition (ball goes below paddle)
        if self.ball.rect.bottom > self.screen_height:
            self.game_over = True

    def _draw(self) -> None:
        """Draw all game elements."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.get_center(),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.get_rect()
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message
        if self.game_over:
            font = pygame.font.Font(None, 72)
            if self.win:
                text = font.render("YOU WIN!", True, (0, 255, 0))
            else:
                text = font.render("GAME OVER", True, (255, 0, 0))
            text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(text, text_rect)
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, updating and rendering
        the game state until the game ends.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()