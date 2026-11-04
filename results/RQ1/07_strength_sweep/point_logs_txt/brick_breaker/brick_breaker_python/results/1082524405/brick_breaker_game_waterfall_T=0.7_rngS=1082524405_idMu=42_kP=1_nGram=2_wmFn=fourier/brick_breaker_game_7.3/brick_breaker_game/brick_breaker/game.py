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

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(position=(screen_width // 2, screen_height // 2),
                         velocity=(4, -4))
        self.paddle = Paddle(position=(screen_width // 2 - 50, screen_height - 50))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = True
        self.bricks_destroyed = 0
        self.balls_lost = 0
        self.max_balls = 3
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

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
                self.bricks.append(Brick(position=(x, y)))

    def update(self) -> bool:
        """Update the game state.
        
        Returns:
            bool: True if the game should continue, False if game over.
        """
        # Handle events
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
        
        if not self.running:
            return False
        
        # Move the paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
        
        # Keep paddle within screen bounds
        self.paddle.set_bounds(0, self.screen_width - self.paddle.width)
        
        # Move the ball
        self.ball.move()
        
        # Handle ball collision with walls
        if self.ball.position[0] <= self.ball.radius or \
           self.ball.position[0] >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
            
        if self.ball.position[1] <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Handle ball collision with paddle
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            
        # Handle ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed:
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.bricks_destroyed += 1
                    self.score.update(10)
                    self.ball.bounce(vertical=True)
                    break  # Only one collision per frame
        
        # Check if ball is out of bounds
        if self.ball.position[1] > self.screen_height:
            self.balls_lost += 1
            # Reset ball position
            self.ball = Ball(position=(self.screen_width // 2, self.screen_height // 2),
                             velocity=(4, -4))
            
        # Check win condition
        if self.score.is_win(self.bricks_destroyed, len(self.bricks)):
            self.running = False
            return False
            
        # Check loss condition
        if self.score.is_loss(self.balls_lost, self.max_balls):
            self.running = False
            return False
            
        return True

    def render(self) -> None:
        """Render the current game state."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(self.screen, self.ball.color, 
                          (int(self.ball.position[0]), int(self.ball.position[1])), 
                          self.ball.radius)
        
        # Draw paddle
        pygame.draw.rect(self.screen, self.paddle.color, self.paddle.rect)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw balls left
        balls_text = font.render(f"Balls: {self.max_balls - self.balls_lost}", True, (255, 255, 255))
        self.screen.blit(balls_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result of the game run ("win", "lose", or "quit").
        """
        while self.running:
            # Update game state
            if not self.update():
                break
                
            # Render the game
            self.render()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Return appropriate result
        if self.score.is_win(self.bricks_destroyed, len(self.bricks)):
            return "win"
        elif self.score.is_loss(self.balls_lost, self.max_balls):
            return "lose"
        else:
            return "quit"