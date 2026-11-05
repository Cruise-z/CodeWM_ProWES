"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import handle_ball_paddle_collision, handle_ball_brick_collision
from brick_breaker.score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle.
    
    Attributes:
        ball (Ball): The game ball.
        paddle (Paddle): The player paddle.
        bricks (List[Brick]): The list of bricks in the game.
        score (Score): The game score tracker.
        screen_width (int): Width of the game screen.
        screen_height (int): Height of the game screen.
        running (bool): Flag indicating if the game is running.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width (int): The width of the game screen. Defaults to 800.
            screen_height (int): The height of the game screen. Defaults to 600.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.running = False
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10.0,
            dx=3.0,
            dy=-3.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 30,
            width=100.0,
            height=15.0,
            speed=5.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                brick_x = brick_offset_x + col * (brick_width + brick_padding)
                brick_y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(brick_x, brick_y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score(self.bricks)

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
            
            # Update game state
            self.update()
            
            # Render the game
            self.render(screen)
            
            # Control frame rate
            clock.tick(60)
        
        pygame.quit()

    def update(self) -> None:
        """Update game state including ball movement, collisions, and scoring."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Handle paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle brick collisions
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.update(self.bricks)
        
        # Check for win condition
        if self.score.is_win():
            self.running = False

    def render(self, screen) -> None:
        """Render the game state to the screen."""
        # Fill screen with black
        screen.fill((0, 0, 0))
        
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
            pygame.Rect(int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen, 
                    (255, 0, 0), 
                    pygame.Rect(int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                )
        
        # Update display
        pygame.display.flip()