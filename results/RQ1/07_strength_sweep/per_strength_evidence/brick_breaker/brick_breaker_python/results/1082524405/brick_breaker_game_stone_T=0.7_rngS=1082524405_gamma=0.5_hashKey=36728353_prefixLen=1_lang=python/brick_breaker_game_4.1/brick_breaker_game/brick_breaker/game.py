"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_ball_paddle_collision,
    check_ball_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle, handling updates and interactions."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with screen dimensions and default entities.

        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Initialize Pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Different point values for different rows
                points = 10 + (rows - row - 1) * 5
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                pygame.quit()
                exit()

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collisions."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle paddle collision
        ball_bbox = self.ball.get_bounding_box()
        paddle_bbox = self.paddle.get_bounding_box()
        if check_ball_paddle_collision(ball_bbox, paddle_bbox):
            self.ball.bounce(vertical=True)
            
        # Handle brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if not brick.is_destroyed():
                brick_bbox = brick.get_bounding_box()
                if check_ball_brick_collision(ball_bbox, brick_bbox):
                    brick.destroy()
                    self.score.increment_bricks_destroyed()
                    self.score.update(brick.points)
                    self.ball.bounce(vertical=True)
                    break  # Only handle one collision per frame
                    
        # Handle ball falling below screen
        if self.ball.y - self.ball.radius > self.screen_height:
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.dx = self.ball.speed
            self.ball.dy = -self.ball.speed

    def _render(self) -> None:
        """Render all game entities to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        paddle_bbox = self.paddle.get_bounding_box()
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            (
                int(paddle_bbox[0]),
                int(paddle_bbox[1]),
                int(paddle_bbox[2] - paddle_bbox[0]),
                int(paddle_bbox[3] - paddle_bbox[1])
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_bbox = brick.get_bounding_box()
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (
                        int(brick_bbox[0]),
                        int(brick_bbox[1]),
                        int(brick_bbox[2] - brick_bbox[0]),
                        int(brick_bbox[3] - brick_bbox[1])
                    )
                )
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """Run the main game loop."""
        running = True
        while running:
            self._handle_events()
            self._update_game_state()
            
            # Check for win condition
            if self.score.is_winner():
                print("Congratulations! You won!")
                running = False
                
            self._render()
            self.clock.tick(60)  # Cap at 60 FPS