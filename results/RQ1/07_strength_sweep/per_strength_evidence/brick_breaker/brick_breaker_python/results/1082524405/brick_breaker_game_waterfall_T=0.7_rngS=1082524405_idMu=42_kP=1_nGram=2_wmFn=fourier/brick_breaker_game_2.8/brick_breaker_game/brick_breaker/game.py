"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score to create a complete gameplay experience.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    ball_paddle_collision,
    ball_brick_collision,
    ball_wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, updates game objects, and handles
    game state transitions such as winning or losing.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen in pixels
            screen_height (int): Height of the game screen in pixels
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = True
        self.won = False
        self.lost = False
        self.balls_left = 3
    
    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for different rows
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                color = colors[row % len(colors)]
                
                brick = Brick(
                    x=x,
                    y=y,
                    width=brick_width,
                    height=brick_height,
                    color=color,
                    points=10
                )
                self.bricks.append(brick)
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events,
        updating game state, and rendering graphics until the game ends.
        """
        while self.running and not self.won and not self.lost:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Show game over screen
        self._show_game_over()
    
    def _handle_events(self) -> None:
        """Handle Pygame events like key presses and window closing."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
    
    def _update(self) -> None:
        """Update all game objects and check for collisions."""
        # Move the paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        wall_collisions = ball_wall_collision(
            self.ball.rect,
            self.screen_width,
            self.screen_height
        )
        
        # Handle wall collisions
        if wall_collisions['left'] or wall_collisions['right']:
            self.ball.bounce(horizontal=True)
        if wall_collisions['top']:
            self.ball.bounce(vertical=True)
        if wall_collisions['bottom']:
            # Ball went below the paddle - lose a life
            self.balls_left -= 1
            if self.balls_left <= 0:
                self.lost = True
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0
                self.ball.rect.x = int(self.ball.x - self.ball.radius)
                self.ball.rect.y = int(self.ball.y - self.ball.radius)
        
        # Check paddle collision
        if ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            # Add some angle based on where the ball hits the paddle
            paddle_center = self.paddle.rect.centerx
            ball_center = self.ball.rect.centerx
            diff = (ball_center - paddle_center) / (self.paddle.width / 2)
            self.ball.speed_x = diff * 5.0
        
        # Check brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed:
                if ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.ball.bounce(vertical=True)
                    self.score.update(brick.points)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check win condition
        if len([b for b in self.bricks if not b.destroyed]) == 0:
            self.won = True
    
    def _render(self) -> None:
        """Draw all game objects to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
            self.paddle.rect
        )
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw balls left
        balls_text = font.render(f"Balls: {self.balls_left}", True, (255, 255, 255))
        self.screen.blit(balls_text, (10, 50))
        
        # Update the display
        pygame.display.flip()
    
    def _show_game_over(self) -> None:
        """Display the game over screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Create game over text
        font = pygame.font.Font(None, 72)
        if self.won:
            text = font.render("You Win!", True, (0, 255, 0))
        else:
            text = font.render("Game Over", True, (255, 0, 0))
        
        # Center the text
        text_rect = text.get_rect(center=(self.screen_width // 2, self.screen_height // 2))
        self.screen.blit(text, text_rect)
        
        # Show final score
        score_font = pygame.font.Font(None, 36)
        score_text = score_font.render(f"Final Score: {self.score.value}", True, (255, 255, 255))
        score_rect = score_text.get_rect(center=(self.screen_width // 2, self.screen_height // 2 + 60))
        self.screen.blit(score_text, score_rect)
        
        # Update the display
        pygame.display.flip()
        
        # Wait for a bit before quitting
        pygame.time.delay(3000)
        pygame.quit()