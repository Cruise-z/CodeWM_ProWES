"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_ball_paddle_collision, check_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with screen dimensions and default entities.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_start_x = brick_padding
        brick_start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = brick_start_x + col * (brick_width + brick_padding)
                y = brick_start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height, 10))
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """Run the main game loop."""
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
            
            # Control frame rate
            self.clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """Update game entities and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real game, this would respond to input)
        # For now, we'll just move it left/right for demo purposes
        self.paddle.move(1)  # Move right
        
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
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_bbox = brick.get_bounding_box()
                
                if check_ball_brick_collision(ball_bbox, brick_bbox):
                    if brick.destroy():
                        self.score.increment_bricks_destroyed()
                        self.score.update(brick.points)
                        self.ball.bounce(vertical=True)
        
        # Check for win condition
        if self.score.is_winner():
            self.running = False

    def _render(self) -> None:
        """Render the game entities to the screen."""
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
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()