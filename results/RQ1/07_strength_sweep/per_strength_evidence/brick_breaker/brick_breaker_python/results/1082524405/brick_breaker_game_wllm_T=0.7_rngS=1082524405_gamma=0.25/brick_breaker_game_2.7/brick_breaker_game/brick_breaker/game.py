"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializing game entities and
coordinating their interactions according to the game rules.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_brick_collision,
    handle_ball_paddle_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker gameplay."""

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
        
        # Create game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def _handle_events(self) -> None:
        """Process game events such as keyboard input and window closing."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _handle_input(self) -> None:
        """Handle player input for paddle movement."""
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision handling."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        wall_hit = handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        if wall_hit != 'none':
            if wall_hit in ['left', 'right']:
                self.ball.bounce('horizontal')
            elif wall_hit in ['top', 'bottom']:
                self.ball.bounce('vertical')
        
        # Handle ball-paddle collision
        paddle_collision, paddle_bounce = handle_ball_paddle_collision(self.ball, self.paddle)
        if paddle_collision:
            self.ball.bounce(paddle_bounce)
        
        # Handle ball-brick collisions
        for brick in self.bricks:
            brick_collision, brick_bounce = handle_ball_brick_collision(self.ball, brick)
            if brick_collision:
                self.ball.bounce(brick_bounce)
                break  # Only handle one collision per frame
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(self.bricks):
            self.running = False
        
        # Check loss condition
        if self.score.is_loss(self.ball.rect.y, self.screen_height):
            self.running = False

    def _draw_game_objects(self) -> None:
        """Draw all game objects to the screen."""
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
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state, processes events,
        updates game objects, and renders the game until the game ends.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._handle_input()
            self._update_game_state()
            self._draw_game_objects()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up Pygame
        pygame.quit()