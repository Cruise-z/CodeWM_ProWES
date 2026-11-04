"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the overall game state and logic flow."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        self._initialize_bricks()
        self.running = False

    def _initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_rows = 5
        brick_cols = 10
        
        # Calculate starting x and y positions to center the bricks
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """Main game loop."""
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
            
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game objects
            self._update_game_state()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._draw(screen)
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()

    def _update_game_state(self) -> None:
        """Update the positions and states of all game objects."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check win condition
        if self.score.is_win(len(self.bricks)):
            print("Congratulations! You won!")
            self.running = False

    def _handle_collisions(self) -> None:
        """Handle all collision detection and responses."""
        # Ball and paddle collision
        ball_rect = self.ball.rect
        paddle_rect = self.paddle.get_rect()
        paddle_collision = handle_ball_paddle_collision(ball_rect, paddle_rect)
        if paddle_collision != 'none':
            self.ball.bounce(paddle_collision)
        
        # Ball and brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                brick_collision = handle_ball_brick_collision(ball_rect, brick_rect)
                if brick_collision != 'none':
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.ball.bounce(brick_collision)
                    self.score.update(1)
        
        # Remove destroyed bricks from the list
        for brick in bricks_to_remove:
            if brick in self.bricks:
                self.bricks.remove(brick)

    def _draw(self, screen: pygame.Surface) -> None:
        """Draw all game objects to the screen."""
        # Draw the ball
        pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), self.ball.radius)
        
        # Draw the paddle
        paddle_rect = self.paddle.get_rect()
        pygame.draw.rect(screen, (0, 255, 0), paddle_rect)
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                pygame.draw.rect(screen, brick.color, brick_rect)
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))