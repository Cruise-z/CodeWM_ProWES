"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between snake, food, and collision detection.
"""

from typing import Tuple, Dict, Any
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game lifecycle."""
    
    def __init__(self, 
                 screen_size: Tuple[int, int] = (800, 600),
                 grid_size: Tuple[int, int] = (40, 30),
                 initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_size: Dimensions of the game window (width, height)
            grid_size: Grid dimensions for food positioning (width, height)
            initial_speed: Initial game speed (moves per second)
        """
        self._screen_size = screen_size
        self._grid_size = grid_size
        self._initial_speed = initial_speed
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        self._paused = False
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode(screen_size)
        self._clock = pygame.time.Clock()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the game result ('quit', 'game_over')
        """
        # Initialize game state
        self._reset_game()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    return "quit"
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        return "quit"
                    elif event.key == pygame.K_p:
                        self._paused = not self._paused
                    elif event.key == pygame.K_r and self._game_over:
                        self._reset_game()
                    elif not self._paused and not self._game_over:
                        self._handle_input(event.key)
            
            # Update game state if not paused
            if not self._paused:
                self._update_game_state()
            
            # Render the game
            self._render_game()
            
            # Control game speed
            self._clock.tick(self._initial_speed)
        
        return "game_over"
    
    def _handle_input(self, key: int) -> None:
        """
        Handle keyboard input for game controls.
        
        Args:
            key: Pygame key constant
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -10))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 10))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-10, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((10, 0))
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        # Move the snake
        self._snake.move()
        
        # Get current positions
        snake_head = self._snake.get_head()
        snake_body = self._snake.get_body()
        food_position = self._food.get_position()
        
        # Check for collisions
        collision_result = self._collision.check_collision(
            snake_head, snake_body, food_position, self._screen_size
        )
        
        # Handle collisions
        if collision_result['head_hit_body'] or collision_result['head_hit_wall']:
            self._game_over = True
        elif collision_result['ate_food']:
            # Grow snake and generate new food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(snake_body)
    
    def _render_game(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        snake_body = self._snake.get_body()
        for segment in snake_body:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], 10, 10)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], 10, 10)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw pause indicator
        if self._paused:
            pause_text = font.render("PAUSED", True, (255, 255, 255))
            self._screen.blit(pause_text, (self._screen_size[0] // 2 - 50, 10))
        
        # Draw game over message
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 0, 0))
            restart_text = font.render("Press R to Restart or ESC to Quit", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2 - 30))
            restart_rect = restart_text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2 + 30))
            
            self._screen.blit(game_over_text, game_over_rect)
            self._screen.blit(restart_text, restart_rect)
        
        # Update display
        pygame.display.flip()
    
    def _reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset(self._grid_size)
        self._score = 0
        self._game_over = False
        self._paused = False