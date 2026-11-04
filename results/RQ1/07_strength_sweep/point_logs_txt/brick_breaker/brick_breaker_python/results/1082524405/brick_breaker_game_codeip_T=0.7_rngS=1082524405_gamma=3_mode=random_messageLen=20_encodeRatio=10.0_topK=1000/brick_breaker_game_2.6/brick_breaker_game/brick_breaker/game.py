"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle, managing entities and game rules."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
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
        """Initialize all game entities."""
        # Create the ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        # Create the paddle
        paddle_x = (self.screen_width - 80) // 2
        self.paddle = Paddle(
            x=paddle_x,
            y=self.screen_height - 30
        )
        
        # Create bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                brick_x = brick_offset_x + col * (brick_width + brick_padding)
                brick_y = 50 + row * (brick_height + brick_padding)
                self.bricks.append(Brick(
                    x=brick_x,
                    y=brick_y,
                    width=brick_width,
                    height=brick_height
                ))
        
        # Initialize score
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))

    def _handle_events(self) -> None:
        """Process game events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        # Wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Ball-paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball-brick collisions
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                # Update score when a brick is destroyed
                self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win():
            self.running = False
        
        # Check loss condition
        if self.score.is_loss(self.ball.get_position()[1], self.screen_height):
            self.running = False

    def _render(self) -> None:
        """Render the game state to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.get_position()[0]), int(self.ball.get_position()[1])),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()

    def run(self) -> None:
        """Run the main game loop."""
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._render()
            
            # Control the frame rate
            self.clock.tick(60)
        
        # Quit Pygame
        pygame.quit()