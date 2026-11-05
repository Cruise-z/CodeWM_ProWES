"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and game state management."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(screen_width=screen_width, screen_height=screen_height,
                         segment_size=segment_size)
        self.collision = Collision(screen_width=screen_width,
                                   screen_height=screen_height,
                                   segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes the Pygame display, handles events, updates game state,
        and renders the game screen until the game is exited.
        """
        # Initialize Pygame display
        pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        clock = pygame.time.Clock()
        
        # Start the game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            if not self.game_over:
                # Update game state
                self._update_game_state()
            
            # Render the game
            self._render_game()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.display.quit()
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
        """
        # Map keys to directions
        key_directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        if key in key_directions:
            self.snake.change_direction(key_directions[key])
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        collision_type = self.collision.check_collision(self.snake, self.food)
        
        # Handle different collision types
        if collision_type == "food":
            # Snake ate food - grow and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
        elif collision_type == "wall" or collision_type == "self":
            # Game over conditions
            self.game_over = True
    
    def _render_game(self) -> None:
        """
        Render the game screen including snake, food, and score.
        """
        # Fill the screen with black background
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(
                pygame.display.get_surface(),
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            pygame.display.get_surface(),
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        pygame.display.get_surface().blit(score_text, (10, 10))
        
        # Draw game over message if applicable
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            pygame.display.get_surface().blit(game_over_text, text_rect)
        
        # Update the display
        pygame.display.flip()