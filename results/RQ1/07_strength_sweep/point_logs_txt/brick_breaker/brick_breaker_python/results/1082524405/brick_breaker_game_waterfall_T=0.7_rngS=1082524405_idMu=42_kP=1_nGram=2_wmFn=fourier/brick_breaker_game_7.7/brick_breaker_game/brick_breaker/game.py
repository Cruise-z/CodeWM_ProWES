"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updating, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball: Ball = None
        self.paddle: Paddle = None
        self.bricks: List[Brick] = []
        self.score: Score = None
        self.running = False
        
        # Initialize Pygame
        pygame.init()
        
        # Create the screen
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game components
        self._initialize_game()

    def _initialize_game(self) -> None:
        """Initialize game components."""
        # Create the ball
        self.ball = Ball(
            position=(self.screen_width // 2, self.screen_height // 2),
            velocity=(4, -4),
            radius=10
        )
        
        # Create the paddle
        self.paddle = Paddle(
            position=(self.screen_width // 2 - 50, self.screen_height - 50),
            width=100,
            height=15,
            color=(255, 255, 255),
            speed=5
        )
        
        # Create bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 80
        brick_height = 30
        brick_padding = 10
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Different colors for different rows
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                brick = Brick(
                    position=(x, y),
                    width=brick_width,
                    height=brick_height,
                    color=color,
                    points=10
                )
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()

    def update(self) -> bool:
        """Update game state.
        
        Returns:
            True if the game should continue, False if it should stop.
        """
        # Handle events
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                return False
        
        # Get pressed keys
        keys = pygame.key.get_pressed()
        
        # Move paddle based on key presses
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
        
        # Keep paddle within screen bounds
        if self.paddle.rect.left < 0:
            self.paddle.rect.left = 0
            self.paddle.position[0] = self.paddle.rect.left
        if self.paddle.rect.right > self.screen_width:
            self.paddle.rect.right = self.screen_width
            self.paddle.position[0] = self.paddle.rect.right - self.paddle.width
        
        # Move the ball
        self.ball.move()
        
        # Handle ball collision with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
        if self.ball.rect.bottom >= self.screen_height:
            # Reset ball position if it goes below the screen
            self.ball.set_position((self.screen_width // 2, self.screen_height // 2))
            self.ball.set_velocity((4, -4))
        
        # Handle ball collision with paddle
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle ball collision with bricks
        bricks_destroyed = 0
        for brick in self.bricks:
            if not brick.is_destroyed():
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update(brick.get_points())
                    bricks_destroyed += 1
        
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if b.is_destroyed()]), len(self.bricks)):
            return False
        
        return True

    def render(self) -> None:
        """Render the game state."""
        # Clear screen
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
            if not brick.is_destroyed():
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

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            A string describing the result of the game.
        """
        self.running = True
        while self.running:
            self.running = self.update()
            self.render()
            self.clock.tick(60)  # 60 FPS
            
        pygame.quit()
        
        # Return game result
        bricks_destroyed = len([b for b in self.bricks if b.is_destroyed()])
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            return "You Win!"
        else:
            return "Game Over"