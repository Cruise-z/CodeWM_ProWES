"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Main game class that orchestrates the brick breaker game lifecycle."""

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
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the bricks
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state."""
        # Move the ball
        self.ball.move()
        
        # Keep the ball in bounds
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Keep the ball from going below the screen (lose a life)
        if self.ball.rect.bottom >= self.screen_height:
            self.score.update(0, lives_lost=True)
            # Reset ball position
            self.ball.rect.x = self.screen_width // 2
            self.ball.rect.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
            
        # Move the paddle
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        self.paddle.move(direction)
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Handle ball-paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Handle ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                
        # Check win condition
        if all(brick.destroyed for brick in self.bricks):
            # In a real implementation, we would handle winning differently
            # For now, we just reset the bricks
            pass
            
        # Check game over condition
        if self.score.is_game_over():
            self.running = False

    def _draw(self) -> None:
        """Draw all game elements."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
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
        self.screen.blit(lives_text, (self.screen_width - 120, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and runs until the game is exited.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            
            # Control the frame rate
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()