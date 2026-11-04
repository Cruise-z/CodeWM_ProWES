"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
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
    handle_wall_collisions
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game entities, and controls
    the main game loop.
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
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2
        )
        
        self.paddle = Paddle(
            x=screen_width / 2,
            y=screen_height - 50
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score system
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Start position for the first brick
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def _handle_events(self) -> None:
        """Process input events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state including positions and interactions."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Check collisions with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check collisions with bricks
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
        
        # Update score
        self.score.update(self.bricks)

    def _draw(self, screen) -> None:
        """Draw all game entities on the screen."""
        # Clear screen
        screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.rect.centerx), int(self.ball.rect.centery)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw win/lose message if game is over
        if self.score.is_win():
            win_text = font.render("You Win!", True, (0, 255, 0))
            screen.blit(win_text, (self.screen_width // 2 - 50, self.screen_height // 2))
        elif self.score.is_loss(self.ball.rect.centery, self.screen_height):
            lose_text = font.render("Game Over!", True, (255, 0, 0))
            screen.blit(lose_text, (self.screen_width // 2 - 70, self.screen_height // 2))

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the game window, and executes
        the game loop until the game is exited.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw(screen)
            
            # Cap the frame rate
            self.clock.tick(60)
            
            # Update the display
            pygame.display.flip()
        
        pygame.quit()