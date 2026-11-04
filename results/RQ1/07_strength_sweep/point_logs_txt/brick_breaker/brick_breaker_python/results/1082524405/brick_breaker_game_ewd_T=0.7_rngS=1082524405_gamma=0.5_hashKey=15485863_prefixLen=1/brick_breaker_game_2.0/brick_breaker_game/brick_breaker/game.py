"""
Game orchestration module for the brick breaker game.

This module coordinates the game lifecycle, managing the main game loop
and integrating all game components.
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
    Main game class that orchestrates the brick breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    collision detection, and scoring system.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Game constants
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        # Game objects
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score: Score = Score()
        
        # Game state
        self.lives: int = 3
        self.running: bool = True
        
        # Create initial bricks
        self._create_bricks()
    
    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
    
    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
    
    def _update(self) -> None:
        """Update game state."""
        # Move the paddle
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        self.paddle.move(direction)
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Handle ball collisions
        # Wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
        
        # Paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.update()
                bricks_to_remove.append(brick)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.rect.bottom > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
            
            # Check for game over
            if self.lives <= 0:
                self.running = False
    
    def _draw(self) -> None:
        """Draw all game elements."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw the ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (self.ball.rect.centerx, self.ball.rect.centery), 
                          self.ball.radius)
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score and lives
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (self.screen_width - 120, 10))
        
        # Update display
        pygame.display.flip()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, updating and rendering
        game elements until the game ends.
        """
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            self.clock.tick(60)
        
        # Display game over message if needed
        if self.lives <= 0:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 0, 0))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            pygame.time.wait(3000)
        
        # Clean up
        pygame.quit()