"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updates, and rendering.
    
    Attributes:
        ball: The game ball object.
        paddle: The player-controlled paddle.
        bricks: List of bricks in the game.
        score: Score tracking object.
        screen_width: Width of the game screen.
        screen_height: Height of the game screen.
        running: Flag indicating if the game loop is running.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800).
            screen_height: Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.running = False
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score(bricks_to_win=len(self.bricks))

    def _create_bricks(self) -> None:
        """Create the initial set of bricks for the game."""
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
                
                # Create brick with different colors for each row
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """Run the main game loop."""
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
            
            # Handle input for paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
            
            # Update game objects
            self.paddle.move(direction)
            self.paddle.keep_in_bounds(self.screen_width)
            
            self.ball.move()
            handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
            
            # Check collisions
            # Ball-paddle collision
            handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Ball-brick collisions
            for brick in self.bricks:
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update(bricks_destroyed=1, points=10)
            
            # Check win condition
            if self.score.is_winner():
                print("Congratulations! You've won!")
                self.running = False
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen,
                (255, 255, 255),
                (self.ball.rect.centerx, self.ball.rect.centery),
                self.ball.rect.width // 2
            )
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)  # Cap at 60 FPS
        
        pygame.quit()