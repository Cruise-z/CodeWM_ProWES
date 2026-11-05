"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game loop, handles user input, updates
    game state, and renders the game components.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600), 
                 grid_size: Tuple[int, int] = (40, 30),
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self.screen_width, self.screen_height = screen_size
        self.grid_width, self.grid_height = grid_size
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake((self.grid_width // 2 * segment_size, 
                           self.grid_height // 2 * segment_size),
                          segment_size)
        self.food = Food(grid_size, segment_size)
        self.collision = Collision(grid_size, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        This method processes keyboard events to change the snake's direction.
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on pressed keys
        for key, direction in directions.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break
                
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method moves the snake, checks for collisions, and handles
        food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if (self.collision.check_wall_collision(self.snake) or 
            self.collision.check_self_collision(self.snake)):
            self.game_over = True
            return
            
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
            
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method initializes the game window and runs the main loop
        until the game ends.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    return "quit"
                    
                # Handle key presses
                if event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
                        return "quit"
                        
                    # Restart game after game over
                    if self.game_over and event.key == pygame.K_SPACE:
                        self.restart_game()
                        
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
            pygame.draw.rect(screen, (255, 0, 0), self.food.get_rect())
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw game over message if needed
            if self.game_over:
                game_over_font = pygame.font.Font(None, 72)
                game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
                restart_font = pygame.font.Font(None, 36)
                restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
                
                screen.blit(game_over_text, 
                          (self.screen_width//2 - game_over_text.get_width()//2, 
                           self.screen_height//2 - 50))
                screen.blit(restart_text, 
                          (self.screen_width//2 - restart_text.get_width()//2, 
                           self.screen_height//2 + 50))
            
            # Update display
            pygame.display.flip()
            
            # Control frame rate
            clock.tick(10)  # 10 FPS
            
        pygame.quit()
        return "game_over"
        
    def restart_game(self) -> None:
        """
        Restart the game to its initial state.
        """
        self.snake.reset((self.grid_width // 2 * self.segment_size, 
                         self.grid_height // 2 * self.segment_size))
        self.food.generate_food()
        self.score = 0
        self.game_over = False