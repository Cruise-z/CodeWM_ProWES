"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game entities.
    
    Attributes:
        screen_width (int): Width of the game screen.
        screen_height (int): Height of the game screen.
        ball (Ball): The game ball object.
        paddle (Paddle): The game paddle object.
        bricks (List[Brick]): List of active bricks in the game.
        score (Score): The current game score.
        running (bool): Flag indicating if the game is running.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen size and entities.
        
        Args:
            screen_width (int): The width of the game screen. Defaults to 800.
            screen_height (int): The height of the game screen. Defaults to 600.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            dx=4.0,
            dy=4.0
        )
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30,
            width=80,
            height=10
        )
        self.bricks: List[Brick] = []
        self.score = Score()
        self.running = False
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Move the ball
            self.ball.move()
            
            # Check collisions
            # Wall collisions
            if self.ball.x <= self.ball.radius or self.ball.x >= self.screen_width - self.ball.radius:
                self.ball.bounce(horizontal=True)
            if self.ball.y <= self.ball.radius:
                self.ball.bounce(vertical=True)
            
            # Paddle collision
            if check_collision(self.ball, self.paddle):
                handle_ball_collision(self.ball, self.paddle)
            
            # Brick collisions
            for brick in self.bricks[:]:  # Iterate over a copy of the list
                if check_collision(self.ball, brick):
                    handle_ball_collision(self.ball, brick)
                    brick.destroy()
                    self.score.update(10)
                    self.bricks.remove(brick)
            
            # Check if ball is out of bounds
            if self.ball.y > self.screen_height:
                self.running = False
            
            # Check win condition
            if not self.bricks:
                self.running = False
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                int(self.ball.radius)
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen,
                (255, 255, 255),
                (
                    int(self.paddle.x),
                    int(self.paddle.y),
                    int(self.paddle.width),
                    int(self.paddle.height)
                )
            )
            
            # Draw bricks
            for brick in self.bricks:
                pygame.draw.rect(
                    screen,
                    (255, 0, 0),
                    (
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_value()}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()