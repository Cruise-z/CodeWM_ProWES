"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle including entities and rules."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen size.
        
        Args:
            screen_width: Width of the game screen. Defaults to 800.
            screen_height: Height of the game screen. Defaults to 600.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(400, 300, 5, -5)
        self.paddle = Paddle(360, 550)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks = []
        for row in range(10):
            for col in range(8):
                brick = Brick(col * 90 + 30, row * 25 + 50)
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False
        self.bricks_destroyed = 0
        self.balls_lost = 0
        self.max_balls = 3

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: A message indicating the game has finished.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move_left()
            if keys[pygame.K_RIGHT]:
                self.paddle.move_right()
            
            # Move the ball
            self.ball.move()
            
            # Check collisions with walls
            if self.ball.x <= 0 or self.ball.x >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if self.ball.y <= 0:
                self.ball.bounce(vertical=True)
            
            # Check collision with paddle
            if check_collision(self.ball.get_rect(), self.paddle.get_rect()):
                self.ball.bounce(vertical=True)
            
            # Check collision with bricks
            for brick in self.bricks[:]:  # Use slice copy to allow modification during iteration
                if brick.exists and check_collision(self.ball.get_rect(), brick.get_rect()):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    self.score.update(10)
                    self.bricks_destroyed += 1
                    break  # Only one brick can be hit per frame
            
            # Check if ball is lost
            if self.ball.y > self.screen_height:
                self.balls_lost += 1
                if self.balls_lost >= self.max_balls:
                    self.running = False
                else:
                    # Reset ball position
                    self.ball.x = 400
                    self.ball.y = 300
                    self.ball.dx = 5
                    self.ball.dy = -5
            
            # Check win condition
            if self.score.is_win(self.bricks_destroyed, len(self.bricks)):
                self.running = False
            
            # Draw everything
            screen.fill((0, 0, 0))
            pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), self.ball.radius)
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.get_rect())
            for brick in self.bricks:
                if brick.exists:
                    pygame.draw.rect(screen, (255, 0, 0), brick.get_rect())
            
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()
        return "Game finished"

    def get_rect(self) -> pygame.Rect:
        """Get the pygame rectangle representation of the game area.
        
        Returns:
            A pygame.Rect object representing the game area.
        """
        return pygame.Rect(0, 0, self.screen_width, self.screen_height)