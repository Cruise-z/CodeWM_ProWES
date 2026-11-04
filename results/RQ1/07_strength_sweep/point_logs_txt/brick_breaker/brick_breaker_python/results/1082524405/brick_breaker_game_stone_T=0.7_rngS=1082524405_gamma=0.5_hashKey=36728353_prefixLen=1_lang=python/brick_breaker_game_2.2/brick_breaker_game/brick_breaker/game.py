"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle, handling updates and rendering."""

    def __init__(self, screen_size: Tuple[int, int] = (800, 600)):
        """Initialize the game with screen size and default game objects.

        Args:
            screen_size: Tuple of (width, height) for the game window.
        """
        self.screen_width, self.screen_height = screen_size
        self.ball = Ball((self.screen_width // 2, self.screen_height // 2), (4, -4))
        self.paddle = Paddle((self.screen_width // 2 - 40, self.screen_height - 30))
        self.bricks: List[Brick] = []
        self.score = Score()
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        start_x = (self.screen_width - (cols * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(rows):
            color = colors[row % len(colors)]
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick((x, y), brick_width, brick_height, color))

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Update game state
            self.ball.move()
            
            # Handle collisions
            handle_ball_paddle_collision(self.ball, self.paddle)
            
            for brick in self.bricks:
                if handle_ball_brick_collision(self.ball, brick):
                    break  # Break to avoid potential issues with modified list during iteration
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(self.bricks):
                print("You win!")
                running = False
            
            # Drawing
            screen.fill((0, 0, 0))
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), 
                              (int(self.ball.position[0]), int(self.ball.position[1])), 
                              self.ball.radius)
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()