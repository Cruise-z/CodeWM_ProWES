"""
Game orchestration module for the Snake game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game loop, handles user input,
    updates game state, and renders the game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake/grid segment in pixels
            initial_speed: Initial speed of the game loop (frames per second)
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        self._initial_speed = initial_speed
        
        # Calculate grid dimensions based on screen size and segment size
        self._grid_width = screen_width // segment_size
        self._grid_height = screen_height // segment_size
        
        # Initialize game components
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self._food = Food(
            grid_width=self._grid_width,
            grid_height=self._grid_height,
            segment_size=segment_size
        )
        self._collision = Collision(
            screen_width=screen_width,
            screen_height=screen_height,
            segment_size=segment_size
        )
        
        # Game state variables
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game loop
        until the game ends. Handles events, updates game state, and
        renders the game components.
        
        Returns:
            A string indicating the final game status ('quit' or 'game_over')
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food(self._snake.get_all_segments())
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for snake direction
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
                    elif event.key == pygame.K_r and self._game_over:
                        # Restart game if 'R' key is pressed after game over
                        self._restart_game()
        
            if not self._game_over:
                # Update game state
                self._update_game_state()
                
                # Draw everything
                self._draw_game(screen)
                
                # Control game speed
                clock.tick(self._speed)
        
        # Clean up pygame
        pygame.quit()
        
        # Return game status
        if not running:
            return 'quit'
        else:
            return 'game_over'
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Get updated snake information
        snake_head = self._snake.get_head_position()
        snake_segments = self._snake.get_all_segments()
        
        # Get food information
        food_position = self._food.get_position()
        
        # Check for collisions
        collision_result = self._collision.check_collision(
            snake_head, snake_segments, food_position
        )
        
        # Handle different collision types
        if collision_result == 'self':
            self._game_over = True
        elif collision_result == 'food':
            # Snake ate food
            self._snake.grow()
            self._score += 1
            # Increase speed slightly with each food eaten
            self._speed = min(self._initial_speed + self._score // 3, 30)
            # Generate new food
            self._food.generate_food(self._snake.get_all_segments())
        elif collision_result == 'boundary':
            self._game_over = True
    
    def _draw_game(self, screen: pygame.Surface) -> None:
        """
        Draw all game components on the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_all_segments():
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press R to Restart", True, (255, 255, 255))
            
            screen.blit(game_over_text, (self._screen_width//2 - 150, self._screen_height//2 - 50))
            screen.blit(restart_text, (self._screen_width//2 - 100, self._screen_height//2 + 20))
        
        # Update display
        pygame.display.flip()
    
    def _restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset((self._screen_width // 2, self._screen_height // 2))
        self._food.generate_food(self._snake.get_all_segments())
        self._score = 0
        self._game_over = False
        self._speed = self._initial_speed