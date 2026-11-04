"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updating, and rendering."""

    def __init__(self, screen_size: Tuple[int, int] = (800, 600)):
        """Initialize the game with default entities and settings.
        
        Args:
            screen_size: The dimensions of the game window (width, height).
        """
        self.screen_width, self.screen_height = screen_size
        self.ball = Ball((self.screen_width // 2, self.screen_height // 2), (4, -4))
        self.paddle = Paddle((self.screen_width // 2 - 50, self.screen_height - 50))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set paddle bounds
        self.paddle.set_bounds(0, self.screen_width - self.paddle.width)

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick((x, y)))

    def update(self) -> bool:
        """Update the game state.
        
        Returns:
            bool: True if the game should continue, False if game over.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (for demonstration, move left and right)
        # In a real implementation this would respond to user input
        if self.ball.position[0] < self.screen_width / 2:
            self.paddle.move(-1)  # Move left
        else:
            self.paddle.move(1)   # Move right
            
        # Ensure paddle stays within bounds
        self.paddle.set_bounds(0, self.screen_width - self.paddle.width)
        
        # Check collisions
        self._handle_collisions()
        
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            return False
            
        # Check loss condition (for simplicity, just checking if ball went below screen)
        if self.ball.position[1] > self.screen_height:
            return False
            
        return True

    def _handle_collisions(self) -> None:
        """Handle all collisions in the game."""
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.score.update(10)
        
        # Ball and paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            # Simple bounce - reverse vertical velocity
            self.ball.bounce(vertical=True)
            
        # Ball and wall collisions
        if self.ball.position[0] <= self.ball.radius or \
           self.ball.position[0] >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
            
        if self.ball.position[1] <= self.ball.radius:
            self.ball.bounce(vertical=True)

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result of the game run ("win" or "lose").
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Update game state
            running = self.update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, self.ball.color, 
                             (int(self.ball.position[0]), int(self.ball.position[1])), 
                             self.ball.radius)
            
            # Draw paddle
            pygame.draw.rect(screen, self.paddle.color, self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
            
        pygame.quit()
        
        # Determine result
        bricks_destroyed = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            return "win"
        else:
            return "lose"