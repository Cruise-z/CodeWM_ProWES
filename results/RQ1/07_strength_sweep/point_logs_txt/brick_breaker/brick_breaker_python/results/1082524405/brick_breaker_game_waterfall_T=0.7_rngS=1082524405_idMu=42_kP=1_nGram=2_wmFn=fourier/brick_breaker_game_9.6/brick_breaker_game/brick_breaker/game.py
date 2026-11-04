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
        self.initialize_game()

    def initialize_game(self) -> None:
        """Initialize game components."""
        # Initialize pygame
        pygame.init()
        
        # Create game objects
        self.ball = Ball(
            position=(self.screen_width // 2, self.screen_height // 2),
            velocity=(4, -4),
            radius=10
        )
        
        self.paddle = Paddle(
            position=(self.screen_width // 2 - 50, self.screen_height - 50),
            width=100,
            height=15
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
                brick = Brick(position=(x, y), width=brick_width, height=brick_height)
                self.bricks.append(brick)
        
        self.score = Score()

    def update(self) -> bool:
        """Update game state.
        
        Returns:
            True if the game should continue, False if game over.
        """
        # Move the ball
        self.ball.move()
        
        # Handle ball collisions
        # Check collision with walls
        if self.ball.position[0] <= self.ball.radius or \
           self.ball.position[0] >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
            
        if self.ball.position[1] <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Check collision with paddle
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        bricks_destroyed = 0
        for brick in self.bricks:
            if not brick.is_destroyed():
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update(brick.get_points())
                    bricks_destroyed += 1
        
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if b.is_destroyed()]), len(self.bricks)):
            return False
            
        # Check loss condition (ball falls below paddle)
        if self.ball.position[1] > self.screen_height:
            return False
            
        return True

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            A string describing the result of the game.
        """
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Clamp paddle to screen bounds
            paddle_left, paddle_right = self.paddle.get_bounds()
            if paddle_left < 0:
                self.paddle.set_position((0, self.paddle.get_position()[1]))
            elif paddle_right > self.screen_width:
                self.paddle.set_position((self.screen_width - self.paddle.width, 
                                        self.paddle.get_position()[1]))
            
            # Update game state
            running = self.update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, self.ball.color, 
                             (int(self.ball.position[0]), int(self.ball.position[1])), 
                             self.ball.radius)
            
            # Draw paddle
            pygame.draw.rect(screen, self.paddle.color, self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
            
        pygame.quit()
        
        # Return appropriate message
        if self.score.is_win(len([b for b in self.bricks if b.is_destroyed()]), len(self.bricks)):
            return "Congratulations! You won!"
        else:
            return "Game Over! Better luck next time."