"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game components.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision, handle_wall_collisions
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, initializes game entities,
    and handles the coordination between different game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the Game instance.
        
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
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        
        # Initialize game entities
        self._initialize_entities()

    def _initialize_entities(self) -> None:
        """Initialize all game entities with default values."""
        # Create ball at center of screen
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        # Create paddle at bottom center
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 50
        )
        
        # Create bricks in a grid pattern
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        self.bricks.clear()
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score tracker
        self.score = Score()

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        # Wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only handle one collision per frame
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win():
            # In a real implementation, this might trigger a win state
            pass
        
        # Check lose condition
        if self.ball.rect.bottom >= self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.rect.x = self.screen_width // 2 - self.ball.radius
            self.ball.rect.y = self.screen_height // 2 - self.ball.radius
            # Reset ball speed
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0

    def _draw(self) -> None:
        """Draw all game entities to the screen."""
        # Clear screen
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.get_position(),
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
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling events,
        updating game state, and rendering graphics until the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Quit pygame
        pygame.quit()