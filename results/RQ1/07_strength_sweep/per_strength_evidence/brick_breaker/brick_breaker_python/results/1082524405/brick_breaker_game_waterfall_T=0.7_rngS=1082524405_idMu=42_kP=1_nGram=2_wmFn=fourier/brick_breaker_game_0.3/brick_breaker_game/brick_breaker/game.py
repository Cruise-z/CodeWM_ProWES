"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game objects, handles
    collisions, and determines game state (win/lose).
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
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
        
        # Game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10.0,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30,
            width=80.0,
            height=10.0,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Game state
        self.score = Score(lives=3)
        self.running = True
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, 10)
                self.bricks.append(brick)

    def _handle_events(self) -> None:
        """Handle Pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_ball(self) -> None:
        """Update ball position and handle wall collisions."""
        self.ball.move()
        
        # Wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Bottom wall - lose a life
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0

    def _update_paddle(self) -> None:
        """Update paddle position based on keyboard input."""
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)

    def _check_collisions(self) -> None:
        """Check for collisions between ball and other game objects."""
        # Ball-paddle collision
        if check_collision(
            self.ball.get_rect(),
            self.paddle.get_rect()
        ):
            self.ball.bounce('vertical')
            
        # Ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(
                self.ball.get_rect(),
                brick.get_rect()
            ):
                brick.destroy()
                self.ball.bounce('vertical')
                break  # Only one collision per frame

    def _update_score(self) -> None:
        """Update the score based on destroyed bricks."""
        self.score.update(self.bricks)

    def _draw_objects(self) -> None:
        """Draw all game objects to the screen."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def _check_game_end_conditions(self) -> None:
        """Check if the game has ended (win or lose)."""
        if self.score.is_game_over():
            self.running = False
        elif self.score.is_win(len(self.bricks)):
            self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating game state
        and rendering the display until the game ends.
        """
        while self.running:
            self._handle_events()
            self._update_ball()
            self._update_paddle()
            self._check_collisions()
            self._update_score()
            self._draw_objects()
            self._check_game_end_conditions()
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()
        
    def get_rect(self) -> Tuple[float, float, float, float]:
        """
        Get the game area's rectangle representation.
        
        Returns:
            Tuple representing the game area's bounding box (x, y, width, height)
        """
        return (0, 0, self.screen_width, self.screen_height)