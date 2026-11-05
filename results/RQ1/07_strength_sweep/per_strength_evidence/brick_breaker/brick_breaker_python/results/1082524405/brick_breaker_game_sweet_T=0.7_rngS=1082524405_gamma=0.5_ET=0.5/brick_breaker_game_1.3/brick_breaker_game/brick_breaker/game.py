"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the main Game class that orchestrates the game's
lifecycle, including initialization, main loop execution, and cleanup.
"""

import pygame
from typing import List, Optional

from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It handles the main game loop and coordinate the interactions
    between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Set up the clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game state
        self.running = False
        
        # Initialize game entities
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(360, 550, 80, 10)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game's execution flow, handling events,
        updating game state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control the frame rate
            self.clock.tick(60)

    def _update(self) -> None:
        """Update the game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for now)
        self._ai_paddle_move()
        
        # Check for collisions
        self._handle_collisions()
        
        # Check win condition
        if not any(brick.exists for brick in self.bricks):
            print("You Win!")
            self.running = False

    def _ai_paddle_move(self) -> None:
        """Simple AI to move the paddle towards the ball."""
        if self.ball.x < self.paddle.x:
            self.paddle.move(-5)
        elif self.ball.x > self.paddle.x + self.paddle.width:
            self.paddle.move(5)

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Wall collisions
        if self.ball.x <= 0 or self.ball.x >= 800:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
        if self.ball.y >= 600:
            print("Game Over!")
            self.running = False
        
        # Paddle collision
        if (self.ball.y + 10 >= self.paddle.y and
            self.ball.x >= self.paddle.x and
            self.ball.x <= self.paddle.x + self.paddle.width):
            self.ball.bounce(vertical=True)
        
        # Brick collisions
        for brick in self.bricks:
            if brick.exists and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)
                break

    def _render(self) -> None:
        """Render the game state to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 10)
        
        # Draw the paddle
        pygame.draw.rect(self.screen, (255, 255, 255),
                        (self.paddle.x, self.paddle.y, 
                         self.paddle.width, self.paddle.height))
        
        # Draw the bricks
        for brick in self.bricks:
            if brick.exists:
                pygame.draw.rect(self.screen, (255, 0, 0),
                               (brick.x, brick.y, 
                                brick.width, brick.height))
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_points()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()