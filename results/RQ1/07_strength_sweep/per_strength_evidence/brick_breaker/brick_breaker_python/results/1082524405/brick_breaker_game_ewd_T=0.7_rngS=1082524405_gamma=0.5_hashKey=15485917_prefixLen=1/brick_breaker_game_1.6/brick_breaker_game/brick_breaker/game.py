"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create the complete gameplay experience.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen (default: 800)
            screen_height (int): Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width / 2, screen_height - 50)
        self.paddle = Paddle(screen_width / 2, screen_height - 20)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Game state
        self.score = Score()
        self.running = True
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, game state updates,
        and rendering until the game ends.
        """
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
            
            # Update game state
            self.update(direction)
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()

    def update(self, paddle_direction: int) -> None:
        """
        Update the game state for one frame.
        
        Args:
            paddle_direction (int): Direction for paddle movement (-1, 0, or 1)
        """
        # Move the paddle
        self.paddle.move(paddle_direction)
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Check for collisions
        # Ball with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
        
        # Ball with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
        
        # Ball with bricks
        for brick in self.bricks:
            if check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                break  # Only handle first collision per frame
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.check_win(self.bricks):
            print("You win!")
            self.running = False
        
        # Check loss condition
        if self.score.check_loss(self.ball.y, self.screen_height):
            print("Game Over!")
            self.running = False

    def render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw game objects
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            self.ball.radius
        )
        
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()