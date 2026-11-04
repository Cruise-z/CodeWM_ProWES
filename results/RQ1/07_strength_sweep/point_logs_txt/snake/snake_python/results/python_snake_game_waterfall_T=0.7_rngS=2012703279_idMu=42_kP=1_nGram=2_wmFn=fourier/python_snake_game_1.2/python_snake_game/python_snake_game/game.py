"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_width: int = 40,
                 grid_height: int = 30,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
            initial_speed: Initial speed of the snake in segments per second
        """
        # Game window settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Grid settings
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Game state
        self.initial_speed = initial_speed
        self.speed = initial_speed
        self.score = 0
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(grid_width // 2 * segment_size, 
                            grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Pygame setup
        self.screen = None
        self.clock = None
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string describing the final game outcome
        """
        # Initialize Pygame
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        game_over = False
        
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if game_over and event.key == pygame.K_SPACE:
                        # Restart game
                        self._reset_game()
                        game_over = False
                    elif not game_over:
                        # Handle snake direction changes
                        self._handle_keydown(event.key)
            
            if not game_over:
                # Update game state
                self._update_game_state()
                
                # Check for collisions
                collision_result = self.collision.check_collision(self.snake, self.food)
                
                if collision_result == "food":
                    self._handle_food_collision()
                elif collision_result == "boundary" or collision_result == "self":
                    game_over = True
                    
            # Render the game
            self._render_game()
            
            # Control game speed
            self.clock.tick(self.speed)
            
        # Clean up
        pygame.quit()
        return "Game ended normally"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to change snake direction.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Check if the key corresponds to a valid direction
        if key in directions:
            # Prevent 180-degree turns
            new_direction = directions[key]
            current_direction = self.snake.direction
            if (new_direction[0] != -current_direction[0] or 
                new_direction[1] != -current_direction[1]):
                self.snake.change_direction(new_direction)
    
    def _update_game_state(self) -> None:
        """Update the game state including snake movement."""
        self.snake.move()
    
    def _handle_food_collision(self) -> None:
        """Handle the event when snake eats food."""
        self.snake.grow()
        self.food.generate_food()
        self.score += 1
        
        # Increase speed slightly with each food eaten
        self.speed = min(self.initial_speed + self.score // 5, 30)
    
    def _render_game(self) -> None:
        """Render the current game state to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if hasattr(self, 'game_over') and self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 20))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 20))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _reset_game(self) -> None:
        """Reset the game to its initial state."""
        # Reset snake
        self.snake = Snake(
            initial_position=(self.grid_width // 2 * self.segment_size, 
                            self.grid_height // 2 * self.segment_size),
            segment_size=self.segment_size
        )
        
        # Reset food
        self.food.generate_food()
        
        # Reset game state
        self.speed = self.initial_speed
        self.score = 0
        self.game_over = False