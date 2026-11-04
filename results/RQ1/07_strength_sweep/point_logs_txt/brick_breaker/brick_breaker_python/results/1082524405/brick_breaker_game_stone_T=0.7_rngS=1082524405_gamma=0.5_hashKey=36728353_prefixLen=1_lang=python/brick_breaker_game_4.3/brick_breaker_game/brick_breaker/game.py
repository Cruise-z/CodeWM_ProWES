"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Optional

from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle and core mechanics."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game window
            screen_height: Height of the game window
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self._initialize_game()

    def _initialize_game(self) -> None:
        """Initialize all game entities and components."""
        # Create ball
        self.ball = Ball(
            position=(self.screen_width // 2, self.screen_height // 2),
            velocity=(3, -3),
            radius=10
        )
        
        # Create paddle
        paddle_y = self.screen_height - 50
        self.paddle = Paddle(
            position=(self.screen_width // 2 - 40, paddle_y),
            width=80,
            height=10
        )
        
        # Create bricks
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_rows = 5
        brick_cols = 10
        
        # Calculate starting x position to center the bricks
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                # Different colors for rows
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(
                    position=(x, y),
                    width=brick_width,
                    height=brick_height,
                    color=color
                ))
        
        # Create score system
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_game_state(self) -> None:
        """Update game entities and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game, this would respond to input)
        # For now, we'll just keep it in place
        # In a full implementation, this would check for key presses
        
        # Handle collisions
        if self.ball and self.paddle:
            # Ball and paddle collision
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
                self.ball.rect, 
                self.paddle.rect
            )
            if horizontal_bounce or vertical_bounce:
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Ball and brick collisions
        if self.ball:
            for brick in self.bricks:
                if not brick.destroyed:
                    horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                        self.ball.rect,
                        brick.rect
                    )
                    if horizontal_bounce or vertical_bounce:
                        self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                        brick.destroy()
                        self.score.increment_destroyed()
                        self.score.update()
                        break  # Only handle one collision per frame for simplicity
        
        # Boundary collisions
        if self.ball:
            # Left and right walls
            if self.ball.position[0] - self.ball.radius <= 0 or \
               self.ball.position[0] + self.ball.radius >= self.screen_width:
                self.ball.bounce(horizontal=True)
            
            # Top wall
            if self.ball.position[1] - self.ball.radius <= 0:
                self.ball.bounce(vertical=True)
            
            # Bottom boundary (loss condition)
            if self.ball.position[1] + self.ball.radius >= self.screen_height:
                # Game over logic would go here
                pass

    def _render(self) -> None:
        """Render all game entities to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball:
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.position[0]), int(self.ball.position[1])),
                self.ball.radius
            )
        
        # Draw paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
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
        if self.score:
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update_game_state()
            self._render()
            self.clock.tick(60)  # 60 FPS
            
        pygame.quit()