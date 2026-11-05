"""Game lifecycle orchestration for the brick breaker game."""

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
    """Orchestrates the game lifecycle including initialization, updating, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball((screen_width // 2, screen_height // 2), (4, -4))
        self.paddle = Paddle((screen_width // 2 - 40, screen_height - 30))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up bricks
        self._setup_bricks()
        
        # Set paddle bounds
        self.paddle.set_bounds(0, screen_width)

    def _setup_bricks(self) -> None:
        """Set up the brick layout."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick((x, y), brick_width, brick_height)
                self.bricks.append(brick)

    def update(self) -> bool:
        """Update the game state.
        
        Returns:
            True if the game should continue, False if game over
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        horizontal_bounce, vertical_bounce = handle_wall_collisions(
            self.ball.rect, 
            self.screen_width, 
            self.screen_height
        )
        
        if horizontal_bounce:
            self.ball.bounce(horizontal=True)
            
        if vertical_bounce:
            # Check if player lost
            if self.ball.rect.bottom >= self.screen_height:
                return False
            else:
                self.ball.bounce(vertical=True)
        
        # Handle paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
        
        # Handle brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed:
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check win condition
        if self.score.is_winner(len([b for b in self.bricks if b.destroyed]), len(self.bricks)):
            return False
        
        return True

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result of the game run ("win" or "lose")
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Update game state
            running = self.update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (int(self.ball.position[0]), int(self.ball.position[1])), 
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
                if not brick.destroyed:
                    pygame.draw.rect(
                        screen, 
                        brick.color, 
                        brick.rect
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()
        
        # Determine final result
        if self.score.is_winner(len([b for b in self.bricks if b.destroyed]), len(self.bricks)):
            return "win"
        else:
            return "lose"