"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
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
    paddle_wall_collision
)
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
        # Initialize Pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game components
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score: Score = Score()
        
        # Game state
        self.lives: int = 3
        self.game_over: bool = False
        self.winner: bool = False
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        self.bricks.clear()
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's main loop including event processing,
        updating game state, and rendering the screen.
        """
        running = True
        
        while running and not self.game_over and not self.winner:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Check for collisions
            self._handle_collisions()
            
            # Check for game over conditions
            self._check_game_conditions()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and paddle collision
        if ball_paddle_collision(self.ball, self.paddle):
            # Simple bounce logic - change direction based on where ball hits paddle
            paddle_center = self.paddle.x + self.paddle.width / 2
            ball_center = self.ball.x
            offset = (ball_center - paddle_center) / (self.paddle.width / 2)
            
            # Adjust bounce angle based on hit position
            self.ball.speed_x = offset * 5
            self.ball.speed_y = -abs(self.ball.speed_y)  # Always bounce upward
            
        # Ball and brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if ball_brick_collision(self.ball, brick) and brick.alive:
                brick.destroy()
                self.score.update(10)
                
                # Reverse ball direction
                self.ball.bounce(horizontal=False, vertical=True)
                
                # Remove destroyed brick from list
                self.bricks.remove(brick)
        
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True, vertical=False)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(horizontal=False, vertical=True)
        if self.ball.y + self.ball.radius >= self.screen_height:
            # Lose a life
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
        
        # Paddle and wall collisions
        if paddle_wall_collision(self.paddle, self.screen_width):
            # Prevent paddle from going out of bounds
            self.paddle.keep_in_bounds(self.screen_width)

    def _check_game_conditions(self) -> None:
        """Check for win/lose conditions."""
        # Check if player has won
        if all(not brick.alive for brick in self.bricks):
            self.winner = True
        
        # Check if player has lost all lives
        if self.lives <= 0:
            self.game_over = True

    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill screen with black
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
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Draw winner message
        if self.winner:
            win_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(win_text, text_rect)
        
        # Draw game over message
        if self.game_over:
            game_over_text = font.render("Game Over", True, (255, 0, 0))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()