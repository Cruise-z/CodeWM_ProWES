"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    Manages the game state, user input, and interactions between
    the snake, food, and collision detection systems.
    """

    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 grid_size: Tuple[int, int] = (20, 15),
                 segment_size: int = 40) -> None:
        """
        Initialize the game with screen and grid parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_size: Number of grid cells (width, height)
            segment_size: Size of each grid cell in pixels
        """
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        self.segment_size = segment_size
        
        # Game entities
        self.snake = Snake(
            initial_position=(grid_size[0] // 2 * segment_size, 
                             grid_size[1] // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_size=grid_size, segment_size=segment_size)
        self.collision = Collision(grid_size=grid_size, segment_size=segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        
        Handles keyboard events to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                else:
                    # Restart game if space is pressed after game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()
    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_positions = self.snake.get_all_positions()
        food_position = self.food.get_position()
        
        collision_result = self.collision.check_collision(
            snake_positions, 
            food_position
        )
        
        # Handle different collision types
        if collision_result == "food":
            # Snake ate food - grow and generate new food
            self.snake.grow()
            self.food.reset()
            self.score += 10
        elif collision_result in ["boundary", "self"]:
            # Game over condition
            self.game_over = True
    
    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self.snake.reset()
        self.food.reset()
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state,
        and renders the game display.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        self.running = True
        while self.running:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render everything
            self._render(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS for reasonable gameplay
            
        # Quit pygame
        pygame.quit()
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill the screen with background color
        screen.fill((0, 0, 0))  # Black background
        
        # Draw the snake
        for segment in self.snake.get_all_positions():
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw the food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_text = font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2-20))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2+30))
            
            screen.blit(game_over_text, game_over_rect)
            screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()