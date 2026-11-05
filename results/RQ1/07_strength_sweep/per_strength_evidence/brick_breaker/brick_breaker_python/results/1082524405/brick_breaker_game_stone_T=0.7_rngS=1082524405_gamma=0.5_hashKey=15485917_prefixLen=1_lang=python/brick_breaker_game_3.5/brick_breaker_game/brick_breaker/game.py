"""
Game orchestration module for the brick breaker game.

This module coordinates the game lifecycle, including initialization,
main game loop, and cleanup. It manages the ball, paddle, bricks, and score.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It controls the main game loop and handles game events.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen size.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.running = False
        self.clock = None
        self.screen = None
        
        # Initialize game objects
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(360, 550, 80, 10)
        
        # Create bricks - 10 rows of 8 bricks each
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))

    def _initialize_pygame(self) -> None:
        """Initialize pygame and create the game window."""
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _handle_collisions(self) -> None:
        """Handle all collisions in the game."""
        # Handle ball-paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle ball-brick collisions
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.increment_bricks_destroyed()
                self.score.update(10)

    def _check_win_condition(self) -> None:
        """Check if the player has won the game."""
        if self.score.is_win():
            self.running = False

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
            (0, 255, 0), 
            (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(
                    self.screen, 
                    brick.color, 
                    (brick.x, brick.y, brick.width, brick.height)
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def _update(self) -> None:
        """Update game state."""
        self.ball.move()
        self.paddle.move(0)  # No movement by default
        self._handle_collisions()
        self._check_win_condition()

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ("win" or "lose")
        """
        self._initialize_pygame()
        self.running = True
        
        while self.running:
            self._handle_events()
            
            # Get keyboard input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            self._update()
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()
        
        # Determine final result
        if self.score.is_win():
            return "win"
        else:
            return "lose"