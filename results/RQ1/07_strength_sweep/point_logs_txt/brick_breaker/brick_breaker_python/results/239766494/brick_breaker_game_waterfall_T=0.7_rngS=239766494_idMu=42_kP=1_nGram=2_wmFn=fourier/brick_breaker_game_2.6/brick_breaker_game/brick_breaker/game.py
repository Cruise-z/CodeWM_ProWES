"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updating, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball((screen_width // 2, screen_height // 2), (4, -4))
        self.paddle = Paddle((screen_width // 2 - 40, screen_height - 30))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.running = False
        self.won = False
        self.lost = False

    def _initialize_bricks(self) -> None:
        """Initialize the bricks in a grid pattern."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + 50
                self.bricks.append(Brick((x, y)))

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result of the game run.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
            self.paddle.move(direction)
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Check win condition
            self._check_win_condition()
            
            # Check loss condition
            self._check_loss_condition()
            
            # Draw everything
            screen.fill((0, 0, 0))
            pygame.draw.circle(
                screen,
                (255, 255, 255),
                (int(self.ball.position[0]), int(self.ball.position[1])),
                self.ball.radius
            )
            pygame.draw.rect(
                screen,
                (255, 255, 255),
                self.paddle.rect
            )
            
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            pygame.display.flip()
            clock.tick(60)
            
            # Exit early if game is over
            if self.won or self.lost:
                self.running = False
        
        pygame.quit()
        
        if self.won:
            return "You won!"
        elif self.lost:
            return "You lost!"
        else:
            return "Game interrupted"

    def _handle_collisions(self) -> None:
        """Handle all collisions in the game."""
        # Ball and paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.ball.bounce(horizontal=True, vertical=True)
                    self.score.update(10)

    def _check_win_condition(self) -> None:
        """Check if the player has won the game."""
        destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(destroyed_bricks, len(self.bricks)):
            self.won = True

    def _check_loss_condition(self) -> None:
        """Check if the player has lost the game."""
        # For simplicity, we'll just check if the ball goes below the paddle
        if self.ball.position[1] > self.screen_height:
            self.lost = True