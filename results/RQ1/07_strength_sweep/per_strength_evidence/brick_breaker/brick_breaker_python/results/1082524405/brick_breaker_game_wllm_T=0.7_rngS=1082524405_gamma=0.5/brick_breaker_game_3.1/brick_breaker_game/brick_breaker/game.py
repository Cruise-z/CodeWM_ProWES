"""
Game lifecycle orchestration for the Brick Breaker game.

This module handles the main game loop, initialization of game components,
and coordination of game events and states.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """Orchestrates the overall game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Generate bricks
        self._generate_bricks()
        
        # Game state
        self.running = False

    def _generate_bricks(self) -> None:
        """Generate the initial set of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = self.screen_width // (brick_width + brick_padding)
        brick_rows = 5
        
        # Clear existing bricks
        self.bricks.clear()
        
        # Create new bricks
        for row in range(brick_rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                
                # Create brick with different colors for each row
                color_map = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                
                brick = Brick(
                    x, 
                    y, 
                    brick_width, 
                    brick_height, 
                    color_map[row % len(color_map)]
                )
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.

        Handles events, updates game state, and renders the game.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)

    def _update_game_state(self) -> None:
        """Update the positions and states of all game entities."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Handle ball-paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle ball-brick collisions
        for brick in self.bricks:
            handle_ball_brick_collision(self.ball, brick)
            
        # Update score based on destroyed bricks
        destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
        self.score.update(destroyed_bricks)
        
        # Check win/lose conditions
        if self.score.is_win(len(self.bricks), destroyed_bricks):
            # Reset ball and paddle for next level
            self.ball.reset_position(self.screen_width // 2, self.screen_height // 2)
            self.paddle.reset_position(self.screen_width // 2, self.screen_height - 50)
            
        if self.score.is_loss(self.ball.rect.y, self.screen_height):
            # Reset ball and paddle for next try
            self.ball.reset_position(self.screen_width // 2, self.screen_height // 2)
            self.paddle.reset_position(self.screen_width // 2, self.screen_height - 50)

    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill the background
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.rect.center,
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
        
        # Update the display
        pygame.display.flip()