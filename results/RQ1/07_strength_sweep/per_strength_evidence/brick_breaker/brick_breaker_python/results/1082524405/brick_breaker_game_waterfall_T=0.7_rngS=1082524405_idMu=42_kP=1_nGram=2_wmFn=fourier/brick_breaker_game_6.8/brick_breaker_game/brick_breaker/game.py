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
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game objects
        self.ball = None
        self.paddle = None
        self.bricks = []
        self.score = None
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False
        
        # Initialize game objects
        self._initialize_game_objects()

    def _initialize_game_objects(self) -> None:
        """Initialize all game objects."""
        # Initialize ball
        ball_position = (self.screen_width // 2, self.screen_height // 2)
        ball_velocity = (5, -5)
        self.ball = Ball(ball_position, ball_velocity)
        
        # Initialize paddle
        paddle_position = (self.screen_width // 2 - 50, self.screen_height - 50)
        self.paddle = Paddle(paddle_position)
        
        # Initialize bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick((x, y), brick_width, brick_height, colors[row % len(colors)])
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: Result message indicating whether the player won or lost.
        """
        self.running = True
        self.game_over = False
        self.win = False
        
        while self.running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Update game state
            self.update()
            
            # Render everything
            self.render()
            
            # Control frame rate
            self.clock.tick(60)
            
        # Return appropriate message
        if self.win:
            return "Congratulations! You won!"
        elif self.game_over:
            return "Game Over! Better luck next time."
        else:
            return "Game stopped."

    def update(self) -> bool:
        """Update the game state for one frame.
        
        Returns:
            bool: True if the game should continue, False if it should stop.
        """
        if not self.running:
            return False
            
        # Handle paddle input
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Ensure paddle stays within screen bounds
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
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed:
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.score.update(10)
                    self.ball.bounce(vertical=True)
                    break  # Only one collision per frame
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
        # Check if player has won
        if self.score.is_win(len([b for b in self.bricks if b.destroyed]), len(self.bricks)):
            self.win = True
            self.game_over = True
            
        # Check if ball is out of bounds (lose condition)
        if self.ball.position[1] > self.screen_height:
            self.game_over = True
            
        return True

    def render(self) -> None:
        """Render the current game state."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.position[0]), int(self.ball.position[1])),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
            self.paddle.rect
        )
        
        # Draw bricks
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