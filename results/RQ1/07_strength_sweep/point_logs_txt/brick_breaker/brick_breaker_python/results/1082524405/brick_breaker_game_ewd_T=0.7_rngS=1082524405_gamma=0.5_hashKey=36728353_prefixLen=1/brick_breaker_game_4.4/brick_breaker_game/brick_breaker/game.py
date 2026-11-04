"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle including setup, updating, and rendering.
    
    Attributes:
        screen_width (int): The width of the game screen.
        screen_height (int): The height of the game screen.
        ball (Ball): The game ball object.
        paddle (Paddle): The game paddle object.
        bricks (List[Brick]): List of bricks in the game.
        score (Score): The game score tracker.
        lives (int): Number of lives the player has.
        running (bool): Whether the game is currently running.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width (int): The width of the game screen. Defaults to 800.
            screen_height (int): The height of the game screen. Defaults to 600.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(screen_width // 2, screen_height - 50)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        self.lives = 3
        self.running = False
        
        # Create bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the bricks for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_rows = 5
        brick_cols = 10
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                # Create bricks with different colors for visual distinction
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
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
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move_left()
            if keys[pygame.K_RIGHT]:
                self.paddle.move_right()
                
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Check for game over conditions
            if self._check_game_over():
                self.running = False
                
            # Drawing
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), (self.ball.x, self.ball.y), self.ball.radius)
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.get_rect())
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed:
                    pygame.draw.rect(screen, brick.color, brick.get_rect())
                    
            # Draw score and lives
            font = pygame.font.SysFont(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            screen.blit(lives_text, (10, 50))
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
            
        pygame.quit()
        
    def _handle_collisions(self) -> None:
        """Handle all collision logic between game objects."""
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        if self.ball.y + self.ball.radius >= self.screen_height:
            # Lose a life
            self.lives -= 1
            # Reset ball position
            self.ball = Ball(self.screen_width // 2, self.screen_height - 50)
            
        # Ball and paddle collision
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(ball_rect, paddle_rect)
            if horizontal_bounce:
                self.ball.bounce(horizontal=True)
            if vertical_bounce:
                self.ball.bounce(vertical=True)
                
        # Ball and brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.is_destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    horizontal_bounce, vertical_bounce = handle_ball_brick_collision(ball_rect, brick_rect)
                    if horizontal_bounce:
                        self.ball.bounce(horizontal=True)
                    if vertical_bounce:
                        self.ball.bounce(vertical=True)
                    brick.destroy()
                    self.score.update(10)
                    bricks_to_remove.append(brick)
                    
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            if brick in self.bricks:
                self.bricks.remove(brick)
                
    def _check_game_over(self) -> bool:
        """Check if the game is over (either win or lose).
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        # Check if player lost all lives
        if self.lives <= 0:
            return True
            
        # Check if all bricks are destroyed (win condition)
        if all(brick.is_destroyed for brick in self.bricks):
            return True
            
        return False