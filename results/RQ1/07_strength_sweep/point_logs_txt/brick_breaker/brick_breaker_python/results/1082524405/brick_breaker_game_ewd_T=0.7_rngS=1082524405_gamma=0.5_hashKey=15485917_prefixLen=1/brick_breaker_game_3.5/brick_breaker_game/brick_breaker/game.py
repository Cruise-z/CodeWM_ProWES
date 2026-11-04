"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which orchestrates the game loop,
manages game entities, and handles the overall game state and flow.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    handle_ball_paddle_collision,
    handle_ball_wall_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, initializes game components,
    and handles the interaction between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.running = False
        
        # Initialize game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = self._create_bricks()
        self.score = Score()
        
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> List[Brick]:
        """
        Create a grid of bricks for the game.
        
        Returns:
            A list of Brick instances arranged in a grid pattern
        """
        bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Starting position for the brick grid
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
                bricks.append(Brick(x, y, brick_width, brick_height, color))
                
        return bricks

    def _handle_events(self) -> None:
        """
        Handle pygame events such as keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
        # Get keyboard state for paddle movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT] or keys[pygame.K_a]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
            self.paddle.move(1)

    def _update(self) -> None:
        """
        Update game state including ball movement, collisions, and score.
        """
        # Move the ball
        self.ball.move()
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Handle collisions
        handle_ball_paddle_collision(self.ball, self.paddle)
        handle_ball_wall_collision(self.ball, self.screen_width, self.screen_height)
        
        # Check brick collisions
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                break  # Break to avoid potential issues with modified list during iteration
                
        # Update score
        self.score.update(self.bricks)
        
        # Check win/lose conditions
        if self.score.check_win_condition(self.bricks):
            self.running = False
        elif self.score.check_loss_condition(self.ball.y, self.screen_height):
            self.running = False

    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        """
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
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and runs until the game ends.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
        
        # Cleanup
        pygame.quit()