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
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each game segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game objects
        self.snake = Snake((segment_size, segment_size), segment_size)
        self.food = Food(self.grid_width, self.grid_height, segment_size)
        self.collision = Collision(self.grid_width, self.grid_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
    
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's movement direction.
        Prevents 180-degree turns (reversing into itself).
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Check for key presses and update direction accordingly
        for key, direction in direction_map.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break  # Only process the first pressed directional key
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.head
        food_position = self.food.get_position()
        
        # Check if snake ate food
        if self.collision.check_collision(snake_head, food_position):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for wall collision
        if self.collision.check_wall_collision(snake_head):
            self.game_over = True
            
        # Check for self collision
        if self.collision.check_self_collision(snake_head, self.snake.get_positions()):
            self.game_over = True
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes the pygame display, handles events, updates game state,
        and renders the game.
        
        Returns:
            A string indicating the game result ("success" or "game_over")
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        clock = pygame.time.Clock()
        
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
                    elif event.key == pygame.K_r and self.game_over:
                        # Reset game state
                        self.__init__(self.screen_width, self.screen_height, self.segment_size)
            
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self.snake.get_positions():
                pygame.draw.rect(screen, (0, 255, 0), 
                               pygame.Rect(segment[0], segment[1], 
                                         self.segment_size, self.segment_size))
            
            # Draw food
            food_pos = self.food.get_position()
            pygame.draw.rect(screen, (255, 0, 0), 
                           pygame.Rect(food_pos[0], food_pos[1], 
                                     self.segment_size, self.segment_size))
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw game over message if needed
            if self.game_over:
                game_over_font = pygame.font.Font(None, 72)
                game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
                restart_font = pygame.font.Font(None, 36)
                restart_text = restart_font.render("Press R to Restart or ESC to Quit", True, (255, 255, 255))
                
                screen.blit(game_over_text, (screen_width // 2 - game_over_text.get_width() // 2, 
                                           screen_height // 2 - game_over_text.get_height() // 2))
                screen.blit(restart_text, (screen_width // 2 - restart_text.get_width() // 2, 
                                         screen_height // 2 + 50))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        return "game_over" if self.game_over else "success"