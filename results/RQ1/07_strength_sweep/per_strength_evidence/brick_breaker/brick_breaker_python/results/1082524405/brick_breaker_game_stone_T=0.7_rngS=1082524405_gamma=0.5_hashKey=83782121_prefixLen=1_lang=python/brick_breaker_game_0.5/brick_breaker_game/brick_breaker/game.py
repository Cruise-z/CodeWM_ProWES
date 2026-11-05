"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score systems while handling game events and rendering.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game entities, and handles
    the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.running = False
        
        # Pygame initialization (will be mocked in tests)
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(rows):
            color = colors[row % len(colors)]
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updates game state,
        and renders the game elements until the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
            
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                print("Congratulations! You won!")
                self.running = False
            
            # Render everything
            self._render()
            
            # Cap the frame rate
            self.clock.tick(60)

    def _handle_collisions(self) -> None:
        """Handle all collision scenarios in the game."""
        # Wall collisions
        wall_collision = handle_wall_collision(
            self.ball,
            self.screen_width,
            self.screen_height
        )
        if wall_collision != 'none':
            self.ball.bounce(wall_collision)
        
        # Paddle collision
        if check_collision(self.ball, self.paddle):
            bounce_direction = handle_ball_paddle_collision(self.ball, self.paddle)
            self.ball.bounce(bounce_direction)
        
        # Brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                bounce_direction = handle_ball_brick_collision(self.ball, brick)
                self.ball.bounce(bounce_direction)
                break  # Only process one collision per frame to prevent multiple brick destructions
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.rect.bottom > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                print("Game Over! You lost all your lives.")
                self.running = False
            else:
                # Reset ball position
                self.ball.rect.x = self.screen_width // 2
                self.ball.rect.y = self.screen_height // 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0

    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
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
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()