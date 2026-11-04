"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle, managing entities and game rules."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        
        # Initialize game entities
        self._initialize_entities()
        
    def _initialize_entities(self) -> None:
        """Initialize all game entities."""
        # Create the ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        # Create the paddle
        self.paddle = Paddle(
            x=self.screen_width // 2 - 40,
            y=self.screen_height - 30,
            width=80,
            height=10,
            speed=8.0
        )
        
        # Create bricks
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                
                # Alternate colors for visual appeal
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                
                color = colors[row % len(colors)]
                
                self.bricks.append(
                    Brick(
                        x=x,
                        y=y,
                        width=brick_width,
                        height=brick_height,
                        color=color,
                        points=10
                    )
                )
        
        # Create score tracker
        self.score = Score()
        
    def run(self) -> None:
        """Run the main game loop."""
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Get pressed keys for paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
                
            # Move the paddle
            if self.paddle:
                self.paddle.move(direction)
            
            # Move the ball
            if self.ball:
                self.ball.move()
            
            # Handle collisions
            if self.ball and self.paddle:
                handle_ball_paddle_collision(self.ball, self.paddle)
                
            if self.ball:
                for brick in self.bricks:
                    if handle_ball_brick_collision(self.ball, brick):
                        break  # Only handle one collision per frame
                        
            # Update score
            if self.score:
                self.score.update(self.bricks)
                
            # Check win/lose conditions
            if self.ball and self.score:
                if self.score.is_game_won(self.bricks):
                    print("Congratulations! You won!")
                    self.running = False
                elif self.score.is_game_lost(self.ball.y, self.screen_height):
                    print("Game Over! You lost.")
                    self.running = False
                    
            # Draw everything
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)
            
        # Quit pygame
        pygame.quit()
        
    def _draw(self) -> None:
        """Draw all game entities on the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        if self.ball:
            pygame.draw.circle(
                self.screen,
                self.ball.color,
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
            
        # Draw the paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen,
                self.paddle.color,
                self.paddle.rect
            )
            
        # Draw the bricks
        for brick in self.bricks:
            if brick.is_active():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw the score
        if self.score:
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
        # Update the display
        pygame.display.flip()