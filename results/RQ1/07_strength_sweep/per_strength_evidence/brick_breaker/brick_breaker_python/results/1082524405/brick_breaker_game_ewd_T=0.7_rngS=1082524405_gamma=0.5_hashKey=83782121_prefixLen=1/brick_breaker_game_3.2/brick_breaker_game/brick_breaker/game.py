"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the main game loop
and coordinating interactions between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.running = False
        
        # Initialize bricks
        self._initialize_bricks()
        
    def _initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Brick configuration
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        # Create bricks
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
    
    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
    
    def _update_game_state(self) -> None:
        """Update the game state including positions and collisions."""
        # Move the ball
        self.ball.move()
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Handle ball-wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Handle ball-paddle collision
        horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
            self.ball.rect, self.paddle.rect
        )
        if horizontal_bounce or vertical_bounce:
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Handle ball-brick collisions
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.alive:
                continue
                
            horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                self.ball.rect, brick.rect
            )
            
            if horizontal_bounce or vertical_bounce:
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                bricks_to_destroy.append(brick)
        
        # Destroy collided bricks and update score
        for brick in bricks_to_destroy:
            brick.destroy()
            self.score.update(10)
        
        # Check if ball is out of bounds (player loses a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.dx = 5
                self.ball.dy = -5
    
    def _draw_entities(self) -> None:
        """Draw all game entities on the screen."""
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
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
            if brick.alive:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (self.screen_width - 120, 10))
        
        # Update display
        pygame.display.flip()
    
    def _check_game_over(self) -> bool:
        """
        Check if the game is over (win or lose conditions).
        
        Returns:
            True if game is over, False otherwise
        """
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.alive)
        if bricks_destroyed >= len(self.bricks):
            return True
            
        # Check loss condition
        if self.lives <= 0:
            return True
            
        return False
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game lifecycle including:
        - Event processing
        - Game state updates
        - Rendering
        - Win/lose conditions
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            self._handle_events()
            
            if not self._check_game_over():
                self._update_game_state()
                self._draw_entities()
            else:
                # Display game over message
                font = pygame.font.Font(None, 74)
                if self.lives <= 0:
                    text = font.render("GAME OVER", True, (255, 0, 0))
                else:
                    text = font.render("YOU WIN!", True, (0, 255, 0))
                
                text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
                self.screen.blit(text, text_rect)
                pygame.display.flip()
                
                # Wait a bit before ending
                pygame.time.wait(3000)
                self.running = False
            
            clock.tick(60)
        
        pygame.quit()