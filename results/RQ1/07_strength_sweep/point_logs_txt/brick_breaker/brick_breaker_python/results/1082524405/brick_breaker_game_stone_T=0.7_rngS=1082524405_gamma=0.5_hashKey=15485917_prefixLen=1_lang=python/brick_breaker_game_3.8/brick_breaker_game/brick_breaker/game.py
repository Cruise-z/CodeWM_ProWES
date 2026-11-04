"""
Game orchestration for the brick breaker game.

This module coordinates the game lifecycle, including initialization,
main game loop, and cleanup. It manages the core game entities and
their interactions.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, game entities, and core game logic.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen size.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        self.running: bool = False
        self.clock: Optional[pygame.time.Clock] = None
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        self._should_exit: Optional[bool] = False

        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _setup_game_objects(self) -> None:
        """Set up game objects with their initial states."""
        # Initialize game objects
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height - 100,
            dx=5,
            dy=-5
        )
        self.paddle = Paddle(
            x=self.screen_width // 2 - 40,
            y=self.screen_height - 50,
            width=80,
            height=10
        )
        self.score = Score()

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Brick collisions
        for brick in self.bricks[:]:  # Create a copy to avoid modification during iteration
            if handle_ball_brick_collision(self.ball, brick):
                # Update score when brick is destroyed
                self.score.update(10)

    def _check_win_condition(self) -> None:
        """Check if the player has won the game."""
        if self.score.is_winner(len(self.bricks)):
            self.running = False

    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # This method is intentionally left empty as drawing
        # is handled outside the core game logic in a real implementation
        pass

    def run(self) -> None:
        """
        Run the main game loop.
        
        The game loop continues until the user closes the window
        or the game ends due to winning/losing.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        # Setup game objects
        self._setup_game_objects()
        
        self.running = True
        self._should_exit = False
        
        while self.running and not self._should_exit:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._should_exit = True
                    self.running = False
            
            # Handle keyboard input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-self.paddle.speed)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(self.paddle.speed)
            
            # Update game state
            self.ball.move()
            self._handle_collisions()
            self._check_win_condition()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()